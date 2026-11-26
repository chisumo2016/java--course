-- Create the database
CREATE SCHEMA IF NOT EXISTS `DemoDB`;

-- Create the database user
CREATE USER IF NOT EXISTS 'demoUser'@'%'
IDENTIFIED BY 'demoPwd';

-- Select the database
USE `DemoDB`;

-- Grant privileges on the DemoDB schema
GRANT ALL PRIVILEGES ON `DemoDB`.*
TO 'demoUser'@'%';

-- Create the account table
CREATE TABLE `account` (
                           `id` INT PRIMARY KEY,
                           `name` VARCHAR(20),
                           `balance` DECIMAL(10,2)
);

-- Insert sample data
INSERT INTO `account` (`id`, `name`, `balance`)
VALUES
    (1, 'a', 1000.00),
    (2, 'ab', 2000.00),
    (3, 'c', 3000.00);

-- Retrieve all records
SELECT * FROM `account`;