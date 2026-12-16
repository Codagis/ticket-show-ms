-- =====================================================================================================
-- Ticket Show - esquema base
-- Convenções (docs/NORMAS_DE_DESENVOLVIMENTO.md, secção 12, e REGRAS_DO_SISTEMA.md, §5):
--   * Chaves UUID v7 geradas pela aplicação (ordenadas no tempo: inserções no fim do índice).
--     Registos de grande volume só de inserção (leituras de check-in, auditoria) usam bigint sequencial.
--   * Enumerações em varchar + CHECK (legível; acrescentar um valor é só trocar o CHECK).
--   * Dinheiro em centavos inteiros (bigint, colunas *_cents), moeda BRL. Nunca float.
--   * Datas/horas em timestamptz (guardadas em UTC); cada evento tem o seu fuso.
--   * Referências entre módulos têm FK; os filhos de um agregado apagam em cascata.
--   * Prefixos: ix_ índice, ux_ índice único, uq_ unique constraint, ck_ check, fk_ chave estrangeira.
-- =====================================================================================================

-- Busca sem acento (vitrine, participantes, check-in) e por semelhança de texto.
create extension if not exists unaccent;
create extension if not exists pg_trgm;

-- unaccent() não é IMMUTABLE e por isso não pode ser usada em índices; esta versão fixa o dicionário.
create function immutable_unaccent(input text) returns text
	language sql
	immutable
	parallel safe
	strict as
$$
	select public.unaccent('public.unaccent'::regdictionary, input);
$$;

-- Texto normalizado para busca: sem acento e em minúsculas.
create function search_text(input text) returns text
	language sql
	immutable
	parallel safe
	strict as
$$
	select lower(public.immutable_unaccent(input));
$$;

-- -----------------------------------------------------------------------------------------------------
-- storage: arquivos enviados para o armazenamento S3 compatível (MinIO local, provedor S3 em produção).
-- Bucket público: capas e fundos de mapa (via CDN). Bucket privado: plantas, KYC, documentos de meia,
-- provas de chargeback, exportações (acesso só por URL assinada de 5 min). RNF-25.
-- -----------------------------------------------------------------------------------------------------
create table stored_file (
	id                uuid          primary key,
	bucket            varchar(63)   not null,
	object_key        varchar(1024) not null,
	visibility        varchar(10)   not null,
	purpose           varchar(30)   not null,
	original_name     varchar(255)  not null,
	content_type      varchar(127)  not null,
	size_bytes        bigint        not null,
	sha256            varchar(64)   not null,
	status            varchar(15)   not null default 'PENDING_SCAN',
	rejection_reason  varchar(255),
	variants          jsonb         not null default '{}',  -- versões geradas (capa em 3 tamanhos WebP): tamanho -> chave
	uploaded_by       uuid,         -- FK para "user" em V2 (upload público do documento de meia não tem conta)
	expires_at        timestamptz,  -- uploads temporários (documento da meia antes do pedido: 1 h)
	created_at        timestamptz   not null default now(),
	deleted_at        timestamptz,
	constraint uq_stored_file_object unique (bucket, object_key),
	constraint ck_stored_file_visibility check (visibility in ('PUBLIC','PRIVATE')),
	constraint ck_stored_file_purpose check (purpose in (
		'EVENT_COVER','MAP_BACKGROUND','FLOOR_PLAN','KYC_DOCUMENT','HALF_PRICE_DOCUMENT',
		'CHARGEBACK_EVIDENCE','DATA_EXPORT','PARTICIPANT_EXPORT','TICKET_PDF')),
	constraint ck_stored_file_status check (status in ('PENDING_SCAN','AVAILABLE','REJECTED','DELETED')),
	constraint ck_stored_file_size check (size_bytes between 0 and 15728640),
	constraint ck_stored_file_sha256 check (sha256 ~ '^[0-9a-f]{64}$'),
	constraint ck_stored_file_rejection check (status <> 'REJECTED' or rejection_reason is not null)
);

create index ix_stored_file_uploaded_by on stored_file (uploaded_by) where uploaded_by is not null;
create index ix_stored_file_sha256 on stored_file (sha256);
-- Limpeza de uploads temporários vencidos (PA-10).
create index ix_stored_file_expires on stored_file (expires_at) where expires_at is not null and deleted_at is null;
