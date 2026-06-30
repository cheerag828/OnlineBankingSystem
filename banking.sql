CREATE DATABASE banking;

USE banking;

CREATE TABLE account(
    accountNo INT PRIMARY KEY,
    name VARCHAR(50),
    balance DOUBLE
);

CREATE TABLE transactions(
    id INT AUTO_INCREMENT PRIMARY KEY,
    accountNo INT,
    type VARCHAR(20),
    amount DOUBLE,
    date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);  