CREATE TABLE customer_order(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(50),
    product_name VARCHAR(100),
    amount DOUBLE,
    version BIGINT,
    payment_method VARCHAR(50)
);