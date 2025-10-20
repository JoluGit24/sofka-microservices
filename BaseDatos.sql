CREATE TABLE person (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `name` varchar(255) NOT NULL,
    `gender` varchar(20),
    `age` int,
    `identification` varchar(50) UNIQUE,
    `address` varchar(255),
    `phone` varchar(20),
    PRIMARY KEY (`id`)
);

CREATE TABLE customer (
    `customer_id` bigint NOT NULL,
    `password` varchar(100),
    `status` varchar(20),
    PRIMARY KEY (`customer_id`),
    FOREIGN KEY (`customer_id`) REFERENCES person(`id`)
);

CREATE TABLE account (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `account_number` varchar(50) NOT NULL UNIQUE,
    `account_type` varchar(50),
    `initial_balance` decimal(15, 2),
    `status` boolean,
    `customer_id` bigint NOT NULL,
    PRIMARY KEY (`id`)
);

CREATE TABLE transaction (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `date_time` datetime,
    `transaction_type` varchar(50),
    `value` decimal(15, 2),
    `balance` decimal(15, 2),
    `account_id` bigint NOT NULL,
    PRIMARY KEY (`id`),
    FOREIGN KEY (`account_id`) REFERENCES account(`id`)
);

INSERT INTO `person` (`id`, `name`, `gender`, `age`, `identification`, `address`, `phone`)
 VALUES (1, 'Jose Lema', 'Masculino', 19, '1710203040', 'Otavalo sn y principal', '098254785');
 
INSERT INTO `customer` (`customer_id`, `password`, `status`)
 VALUES (1, '1234', 1);
 
INSERT INTO `person` (`id`, `name`, `gender`, `age`, `identification`, `address`, `phone`)
 VALUES (2, 'Marianela Montalvo', 'Femenino', 20, '1711223344', 'Amazonas y NNUU', '097548965');
 
INSERT INTO `customer` (`customer_id`, `password`, `status`)
 VALUES (2, '5678', 1);

INSERT INTO `person` (`id`, `name`, `gender`, `age`, `identification`, `address`, `phone`)
 VALUES (3, 'Juan Osorio', 'Masculino', 21, '1790807060', '13 junio y Equinoccial', '098874587');
 
INSERT INTO `customer` (`customer_id`, `password`, `status`)
 VALUES (3, '1245', 1);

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
