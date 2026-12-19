
CREATE TABLE order_shipment(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    version INT,
    shipping_method VARCHAR(50),
    
    customer_order_id BIGINT UNIQUE, -- cột tham chiếu ở @JoinClumn

    CONSTRAINT fk_shipment_order 
        FOREIGN KEY (customer_order_id) 
        REFERENCES customer_order(id)
);