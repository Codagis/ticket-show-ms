-- -----------------------------------------------------------------------------------------------------
-- Valores iniciais das configurações da plataforma (REGRAS §5.4, §5.9; T-09.07). A equipe altera depois
-- pela tela de Pagamentos e gateway; o ambiente começa em sandbox.
-- -----------------------------------------------------------------------------------------------------
insert into platform_setting (key, value) values
	('payment.environment',                '"SANDBOX"'),
	('payment.methods',                    '{"pix": true, "creditCard": true, "boleto": true}'),
	('payment.installments',               '{"maximum": 12, "interestFree": 1}'),
	('payment.pix_expiration_minutes',     '30'),
	('payment.boleto_expiration_days',     '3'),
	('payment.antifraud',                  '{"enabled": true, "reviewAboveScore": 70}'),
	('platform.service_fee_rate',          '10.00'),
	('order.max_tickets',                  '6'),
	('order.seat_hold_minutes',            '10'),
	('payout.minimum_cents',               '1000'),
	('payout.release_days_after_event',    '2');
