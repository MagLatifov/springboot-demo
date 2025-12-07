CREATE TABLE IF NOT EXISTS orders(
       id BIGSERIAL PRIMARY KEY,
       customer_name VARCHAR(150) NOT NULL,
       order_date DATE,
       order_amount NUMERIC(6,2)
)