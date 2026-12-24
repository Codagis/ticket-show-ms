-- Dados de exemplo para o painel de jobs (RNF-26), só em dev. Rodar no ticket-show-db (porta 5433).
-- Apaga só as execuções de exemplo (nomes "exemplo-*") antes de inserir.
delete from scheduled_job_run where job_name like 'exemplo-%';

insert into scheduled_job_run (job_name, status, processed_count, error_message, started_at, finished_at)
values
	('exemplo-expirar-reservas', 'SUCCEEDED', 42, null, now() - interval '10 minutes', now() - interval '10 minutes' + interval '1520 milliseconds'),
	('exemplo-expirar-reservas', 'FAILED', 0, 'IllegalStateException: banco indisponível', now() - interval '5 minutes', now() - interval '5 minutes' + interval '300 milliseconds'),
	('exemplo-lembrete-evento', 'SUCCEEDED', 12, null, now() - interval '1 hour', now() - interval '1 hour' + interval '4 seconds'),
	('exemplo-repasse', 'RUNNING', 0, null, now() - interval '30 seconds', null);
