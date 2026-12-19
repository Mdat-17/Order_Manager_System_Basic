
CREATE TABLE order_shipment(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(50),
    payment_method VARCHAR(50),
    version BIGINT,
    customer_order_id BIGINT UNIQUE,
    CONSTRAINT fk_shipment_order 
        FOREIGN KEY (customer_order_id) 
        REFERENCES customer_order(id)
);