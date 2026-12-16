-- Dados de demonstração (RNF-03): as contas do protótipo, carregadas só no perfil dev
-- (spring.flyway.locations do perfil dev inclui classpath:db/seed). Nunca roda em teste nem em produção.
--
-- Migration repetível: o Flyway a executa de novo sempre que este arquivo muda. Por isso todo insert usa
-- ids fixos e "on conflict do nothing": rodar outra vez não duplica nem sobrescreve o que foi alterado na tela.
--
-- O login é do Keycloak: external_subject é o "sub" do usuário no realm. As contas só entram quando o realm de
-- desenvolvimento tiver usuários com estes mesmos ids (senha de demonstração do protótipo: demo1234).

insert into "user" (id, external_subject, name, email, cpf, phone, interest_genres, marketing_consent, created_at)
values
	('01940000-0000-7000-8000-000000000001', '01940000-0000-7000-8000-000000000001', 'Equipe da Plataforma', 'admin@demo.com', null, null, '{}', false, now() - interval '400 days'),
	('01940000-0000-7000-8000-000000000002', '01940000-0000-7000-8000-000000000002', 'Ana Souza', 'ana@demo.com', '52998224725', '(11) 98888-1234', '{MUSIC,THEATER}', true, now() - interval '200 days'),
	('01940000-0000-7000-8000-000000000003', '01940000-0000-7000-8000-000000000003', 'Marina Duarte', 'org@demo.com', null, null, '{}', false, now() - interval '400 days'),
	('01940000-0000-7000-8000-000000000004', '01940000-0000-7000-8000-000000000004', 'Rafael Menezes', 'noite@demo.com', '37155241006', null, '{}', false, now() - interval '2 days'),
	('01940000-0000-7000-8000-000000000005', '01940000-0000-7000-8000-000000000005', 'Paula Ribeiro', 'aprender@demo.com', null, null, '{}', false, now() - interval '300 days'),
	('01940000-0000-7000-8000-000000000006', '01940000-0000-7000-8000-000000000006', 'Jorge Lima', 'correr@demo.com', null, null, '{}', false, now() - interval '6 days'),
	('01940000-0000-7000-8000-000000000007', '01940000-0000-7000-8000-000000000007', 'Luiz Fonseca', 'palco@demo.com', null, null, '{}', false, now() - interval '220 days'),
	('01940000-0000-7000-8000-000000000008', '01940000-0000-7000-8000-000000000008', 'Bianca Editora', 'editor@demo.com', null, null, '{}', false, now() - interval '30 days')
on conflict do nothing;

insert into user_role (user_id, role)
values
	('01940000-0000-7000-8000-000000000001', 'PLATFORM_SUPER_ADMIN'),
	('01940000-0000-7000-8000-000000000002', 'PARTICIPANT'),
	('01940000-0000-7000-8000-000000000003', 'ORGANIZER'),
	('01940000-0000-7000-8000-000000000004', 'ORGANIZER'),
	('01940000-0000-7000-8000-000000000005', 'ORGANIZER'),
	('01940000-0000-7000-8000-000000000006', 'ORGANIZER'),
	('01940000-0000-7000-8000-000000000007', 'ORGANIZER'),
	('01940000-0000-7000-8000-000000000008', 'PARTICIPANT')
on conflict do nothing;

insert into organizer (id, owner_user_id, public_name, document_type, document_number, legal_name, responsible_name,
	responsible_cpf, address, status, verified_at, created_at)
values
	('01940000-0000-7000-8000-000000000011', '01940000-0000-7000-8000-000000000003', 'Produtora Exemplo', 'CNPJ', '12345678000190',
		'Produtora Exemplo Eventos Ltda.', 'Marina Duarte', null, 'Rua das Flores, 120 · São Paulo – SP', 'VERIFIED',
		now() - interval '398 days', now() - interval '400 days'),
	('01940000-0000-7000-8000-000000000012', '01940000-0000-7000-8000-000000000004', 'Coletivo Noite', 'CPF', '37155241006',
		'Rafael Menezes', 'Rafael Menezes', '37155241006', 'Av. Atlântica, 2200, ap. 801 · Rio de Janeiro – RJ', 'PENDING',
		null, now() - interval '2 days'),
	('01940000-0000-7000-8000-000000000013', '01940000-0000-7000-8000-000000000005', 'Instituto Aprender', 'CNPJ', '23456789000101',
		'Instituto Aprender de Educação', 'Paula Ribeiro', null, 'Rua Augusta, 900 · São Paulo – SP', 'VERIFIED',
		now() - interval '298 days', now() - interval '300 days'),
	('01940000-0000-7000-8000-000000000014', '01940000-0000-7000-8000-000000000006', 'Associação Correr', 'CNPJ', '34567890000112',
		'Associação Correr pela Vida', 'Jorge Lima', null, 'Rua Gavião Peixoto, 50 · Niterói – RJ', 'PENDING',
		null, now() - interval '6 days'),
	('01940000-0000-7000-8000-000000000015', '01940000-0000-7000-8000-000000000007', 'Bar do Palco', 'CNPJ', '45678901000123',
		'Bar do Palco Entretenimento Ltda.', 'Luiz Fonseca', null, 'Rua Sapucaí, 300 · Belo Horizonte – MG', 'VERIFIED',
		now() - interval '218 days', now() - interval '220 days')
on conflict do nothing;

insert into bank_account (organizer_id, bank_code, branch_number, account_number, account_type, holder_name, holder_document)
values
	('01940000-0000-7000-8000-000000000011', '341', '0412', '55210-3', 'CHECKING', 'Produtora Exemplo Eventos Ltda.', '12345678000190'),
	('01940000-0000-7000-8000-000000000012', '260', '0001', '8812004-1', 'PAYMENT', 'Rafael Menezes', '37155241006'),
	('01940000-0000-7000-8000-000000000013', '001', '3321', '10021-8', 'CHECKING', 'Instituto Aprender de Educação', '23456789000101'),
	('01940000-0000-7000-8000-000000000014', '104', '1210', '3321-0', 'CHECKING', 'Associação Correr pela Vida', '34567890000112'),
	('01940000-0000-7000-8000-000000000015', '237', '2201', '40012-2', 'CHECKING', 'Bar do Palco Entretenimento Ltda.', '45678901000123')
on conflict do nothing;

insert into organizer_member (id, organizer_id, user_id, name, email, role, status, invited_by, activated_at, created_at)
values
	('01940000-0000-7000-8000-000000000021', '01940000-0000-7000-8000-000000000011', '01940000-0000-7000-8000-000000000008',
		'Bianca Editora', 'editor@demo.com', 'EDITOR', 'ACTIVE', '01940000-0000-7000-8000-000000000003',
		now() - interval '30 days', now() - interval '30 days'),
	('01940000-0000-7000-8000-000000000022', '01940000-0000-7000-8000-000000000011', null,
		'Fábio Contas', 'financeiro@produtora.com', 'FINANCE', 'INVITED', '01940000-0000-7000-8000-000000000003',
		null, now() - interval '2 days')
on conflict do nothing;
