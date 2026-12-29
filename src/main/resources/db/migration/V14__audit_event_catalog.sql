-- -----------------------------------------------------------------------------------------------------
-- RNF-27: catálogo das ações sensíveis da auditoria de negócio (REGRAS §5.6). Os valores são os nomes das
-- constantes de AuditAction e AuditTargetType; uma ação nova entra no enum e aqui, por migration nova.
-- -----------------------------------------------------------------------------------------------------
alter table audit_event add constraint ck_audit_event_action check (action in (
	'MODERATION_DECIDED', 'ORGANIZER_VERIFICATION_DECIDED', 'ORGANIZER_DOCUMENT_REVIEWED', 'VENUE_MAP_REVIEWED',
	'REFUND_APPROVED', 'REFUND_DENIED', 'CHARGEBACK_UPDATED', 'BUYER_BLOCKED', 'BUYER_UNBLOCKED',
	'TICKET_HOLDER_CHANGED', 'BANK_ACCOUNT_CHANGED', 'PAYOUT_REQUESTED', 'TEAM_ROLE_CHANGED', 'PLATFORM_ROLE_CHANGED',
	'CHECKIN_STAFF_CHANGED', 'PERSONAL_DATA_EXPORTED', 'DOCUMENT_VIEWED'));

alter table audit_event add constraint ck_audit_event_target_type check (target_type in (
	'EVENT_MODERATION', 'ORGANIZER', 'ORGANIZER_DOCUMENT', 'VENUE_MAP_REQUEST', 'REFUND', 'CHARGEBACK', 'BLOCKED_BUYER',
	'TICKET', 'BANK_ACCOUNT', 'PAYOUT', 'ORGANIZER_MEMBER', 'USER', 'CHECKIN_STAFF', 'EVENT', 'EXPORT_JOB',
	'DATA_SUBJECT_REQUEST', 'STORED_FILE'));
