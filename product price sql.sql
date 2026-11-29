CREATE DATABASE product_db;

USE product_db;

CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    price DOUBLE,
    stock_quantity INT
);

INSERT INTO products VALUES
(101, 'Laptop', 55000, 10),
(102, 'Mobile', 25000, 20),
(103, 'Keyboard', 1500, 30),
(104, 'Monitor', 8000, 15),
(105, 'Mouse', 500, 40);

SELECT * FROM products;