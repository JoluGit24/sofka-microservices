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