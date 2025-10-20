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