CREATE TABLE IF NOT EXISTS `contact` (
    `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    `name` VARCHAR(30) NOT NULL,
    `surname` VARCHAR(80),
    `ddd` VARCHAR(5),
    `phone_number` VARCHAR(20) NOT NULL,
    `email` VARCHAR(80),
    `logradouro` VARCHAR(100),
    PRIMARY KEY (`id`)
);
