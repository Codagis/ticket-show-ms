-- Roda depois de cada migration: liga a auditoria automática às tabelas novas (idempotente).
select audit_attach_change_triggers();
