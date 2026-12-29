package br.com.ticketshow.commons.config;

import br.com.ticketshow.commons.dto.ApiProblem;
import br.com.ticketshow.commons.enums.ErrorCode;
import br.com.ticketshow.commons.exception.ApiException;
import br.com.ticketshow.commons.exception.CodedFailure;
import br.com.ticketshow.commons.service.ErrorMetrics;
import br.com.ticketshow.commons.vo.TraceId;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.TypeMismatchException;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import tools.jackson.core.JacksonException;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Tratamento global de erros (RNF-19, REGRAS §5.2): toda falha vira ApiProblem em application/problem+json, com o código do catálogo, mensagem em pt-BR pronta para o usuário, fields em VALIDACAO (todos os erros numa resposta só) e o traceId da requisição; cada erro é contado por código (ErrorMetrics, RNF-32). Erro inesperado vira 500 ERRO_INTERNO com mensagem genérica: os detalhes vão só para o log, com o mesmo traceId.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
@Slf4j
@RestControllerAdvice
@RequiredArgsConstructor
public class ApiExceptionHandler extends ResponseEntityExceptionHandler {

	private static final String REQUIRED = "Obrigatório.";

	private static final String INVALID_VALUE = "Valor inválido.";

	private static final String VALIDATION_DETAIL = "Confira os campos destacados.";

	private static final String INTERNAL_DETAIL = "Algo deu errado do nosso lado. Tente de novo em instantes; se continuar, informe o código de rastreio ao suporte.";

	private final ErrorMetrics errorMetrics;

	@ExceptionHandler(ApiException.class)
	public ResponseEntity<Object> application(ApiException exception, HttpServletRequest request) {
		return respond(request, exception.code().getHttpStatus(), exception.code(), exception.detail(), null, HttpHeaders.EMPTY);
	}

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<Object> constraintViolation(ConstraintViolationException exception, HttpServletRequest request) {
		Map<String, String> fields = new LinkedHashMap<>();
		exception.getConstraintViolations().forEach(violation ->
				fields.putIfAbsent(lastNode(violation.getPropertyPath().toString()), violation.getMessage()));
		return validation(request, fields);
	}

	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<Object> accessDenied(AccessDeniedException exception, HttpServletRequest request) {
		Optional<CodedFailure> coded = Optional.of(exception)
				.filter(AuthorizationDeniedException.class::isInstance)
				.map(denied -> ((AuthorizationDeniedException) denied).getAuthorizationResult())
				.filter(CodedFailure.class::isInstance)
				.map(CodedFailure.class::cast);
		ErrorCode code = coded.map(CodedFailure::code).orElse(ErrorCode.AUTH_SEM_PERMISSAO);
		String detail = coded.map(CodedFailure::detail).orElse("Você não tem permissão para esta ação.");
		return respond(request, code.getHttpStatus(), code, detail, null, HttpHeaders.EMPTY);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<Object> unexpected(Exception exception, HttpServletRequest request) {
		log.error("Erro inesperado em {} {}", request.getMethod(), request.getRequestURI(), exception);
		return internalError(request);
	}

	@Override
	protected ResponseEntity<Object> handleExceptionInternal(Exception exception, Object body, HttpHeaders headers,
			HttpStatusCode statusCode, WebRequest webRequest) {
		HttpServletRequest request = ((ServletWebRequest) webRequest).getRequest();
		int status = statusCode.value();
		Map<String, String> fields = fieldsOf(exception);
		if (!fields.isEmpty()) {
			return validation(request, fields);
		}
		if (status >= 500) {
			log.error("Erro do Spring MVC em {} {}", request.getMethod(), request.getRequestURI(), exception);
			return internalError(request);
		}
		ErrorCode code = ErrorCode.forStatus(status);
		return respond(request, status, code, detailFor(exception, code), null, headers);
	}

	private static Map<String, String> fieldsOf(Exception exception) {
		Map<String, String> fields = new LinkedHashMap<>();
		if (exception instanceof BindException bind) {
			bind.getGlobalErrors().forEach(error -> fields.putIfAbsent(error.getObjectName(), error.getDefaultMessage()));
			bind.getFieldErrors().forEach(error -> fields.putIfAbsent(error.getField(), error.getDefaultMessage()));
		}
		if (exception instanceof HandlerMethodValidationException validation) {
			validation.getParameterValidationResults().forEach(result -> result.getResolvableErrors().forEach(error ->
					fields.putIfAbsent(fieldName(result.getMethodParameter().getParameterName(), error), error.getDefaultMessage())));
		}
		if (exception instanceof MissingServletRequestParameterException missing) {
			fields.put(missing.getParameterName(), REQUIRED);
		}
		if (exception instanceof MissingRequestHeaderException missing) {
			fields.put(missing.getHeaderName(), REQUIRED);
		}
		if (exception instanceof MissingServletRequestPartException missing) {
			fields.put(missing.getRequestPartName(), REQUIRED);
		}
		if (exception instanceof MethodArgumentTypeMismatchException mismatch) {
			fields.put(mismatch.getName(), INVALID_VALUE);
		}
		if (exception instanceof TypeMismatchException mismatch && mismatch.getPropertyName() != null) {
			fields.putIfAbsent(mismatch.getPropertyName(), INVALID_VALUE);
		}
		if (exception instanceof HttpMessageNotReadableException unreadable) {
			jsonPathOf(unreadable).ifPresent(path -> fields.put(path, INVALID_VALUE));
		}
		return fields;
	}

	private static String fieldName(String parameter, MessageSourceResolvable error) {
		if (error instanceof FieldError fieldError) {
			return fieldError.getField();
		}
		return parameter;
	}

	private static Optional<String> jsonPathOf(HttpMessageNotReadableException exception) {
		Throwable cause = exception.getCause();
		while (cause != null && !(cause instanceof JacksonException)) {
			cause = cause.getCause();
		}
		if (cause == null) {
			return Optional.empty();
		}
		StringBuilder path = new StringBuilder();
		for (JacksonException.Reference reference : ((JacksonException) cause).getPath()) {
			appendReference(path, reference);
		}
		return Optional.of(path.toString()).filter(text -> !text.isEmpty());
	}

	private static void appendReference(StringBuilder path, JacksonException.Reference reference) {
		if (reference.getPropertyName() != null) {
			path.append(Optional.of(".").filter(dot -> !path.isEmpty()).orElse("")).append(reference.getPropertyName());
			return;
		}
		if (reference.getIndex() >= 0) {
			path.append('[').append(reference.getIndex()).append(']');
		}
	}

	private static String lastNode(String propertyPath) {
		int dot = propertyPath.indexOf('.');
		if (dot < 0) {
			return propertyPath;
		}
		return propertyPath.substring(dot + 1);
	}

	private static String detailFor(Exception exception, ErrorCode code) {
		if (exception instanceof HttpMessageNotReadableException) {
			return "O corpo da requisição não é um JSON válido.";
		}
		if (code == ErrorCode.RECURSO_NAO_ENCONTRADO) {
			return "Não encontramos o que você procurou.";
		}
		return "A requisição não é aceita por esta rota.";
	}

	private ResponseEntity<Object> validation(HttpServletRequest request, Map<String, String> fields) {
		ErrorCode code = ErrorCode.VALIDACAO;
		return respond(request, code.getHttpStatus(), code, VALIDATION_DETAIL, Map.copyOf(fields), HttpHeaders.EMPTY);
	}

	private ResponseEntity<Object> internalError(HttpServletRequest request) {
		ErrorCode code = ErrorCode.ERRO_INTERNO;
		return respond(request, code.getHttpStatus(), code, INTERNAL_DETAIL, null, HttpHeaders.EMPTY);
	}

	private ResponseEntity<Object> respond(HttpServletRequest request, int status, ErrorCode code, String detail,
			Map<String, String> fields, HttpHeaders headers) {
		errorMetrics.count(code, status);
		ApiProblem problem = new ApiProblem("about:blank", code.getLabel(), status, detail, request.getRequestURI(), code, fields,
				TraceId.from(request).value());
		return ResponseEntity.status(status).headers(headers).contentType(MediaType.APPLICATION_PROBLEM_JSON).body(problem);
	}

}
