CREATE TABLE IF NOT EXISTS tb_product (
    product_id SERIAL PRIMARY KEY,
    product_title VARCHAR(150) UNIQUE NOT NULL,
    product_price NUMERIC(10, 2) NOT NULL,
    product_brand VARCHAR(100) NOT NULL,
    product_category VARCHAR(100) NOT NULL,
    product_description TEXT NOT NULL,
    creation_date TIMESTAMP
);