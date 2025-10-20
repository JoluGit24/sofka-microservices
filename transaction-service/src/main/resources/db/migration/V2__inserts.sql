INSERT INTO `account` (`id`, `account_number`, `account_type`, `initial_balance`, `status`, `customer_id`)
VALUES (1, '478758', 'Ahorros', 2000.00, 1, 1);

INSERT INTO `account` (`id`, `account_number`, `account_type`, `initial_balance`, `status`, `customer_id`)
VALUES (2, '225487', 'Corriente', 100.00, 1, 2);

INSERT INTO `account` (`id`, `account_number`, `account_type`, `initial_balance`, `status`, `customer_id`)
VALUES (3, '495878', 'Ahorros', 0.00, 1, 3);

INSERT INTO `account` (`id`, `account_number`, `account_type`, `initial_balance`, `status`, `customer_id`)
VALUES (4, '496825', 'Ahorros', 540.00, 1, 2);

INSERT INTO `account` (`id`, `account_number`, `account_type`, `initial_balance`, `status`, `customer_id`)
VALUES (5, '585545', 'Corriente', 1000.00, 1, 1);

INSERT INTO `transaction` (`id`, `date_time`, `transaction_type`, `value`, `balance`, `account_id`)
VALUES (1, '2025-10-18 19:30:00', 'Retiro', -575.00, 1425.00, 1);

INSERT INTO `transaction` (`id`, `date_time`, `transaction_type`, `value`, `balance`, `account_id`)
VALUES (2, '2025-10-2 20:30:00', 'Deposito', 600.00, 700.00, 2);

INSERT INTO `transaction` (`id`, `date_time`, `transaction_type`, `value`, `balance`, `account_id`)
VALUES (3, '2025-10-20 21:30:00', 'Deposito', 150.00, 150.00, 3);

INSERT INTO `transaction` (`id`, `date_time`, `transaction_type`, `value`, `balance`, `account_id`)
VALUES (4, '2025-10-8 22:30:00', 'Retiro', -540.00, 0.00, 4);