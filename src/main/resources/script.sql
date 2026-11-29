CREATE TABLE customer(
    ID SERIAL PRIMARY KEY,
    NAME VARCHAR(100) NOT NULL,
    EMAIL VARCHAR(100) UNIQUE
);

CREATE TABLE orders (
    id SERIAL PRIMARY KEY,
    customer_id INT NOT NULL REFERENCES customer(id),
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    total DECIMAL(10, 2) NOT NULL
);

CREATE TABLE order_item(
    id SERIAL PRIMARY KEY,
    order_id INT NOT NULL REFERENCES orders(id),
    product_name VARCHAR(100) NOT NULL,
    quantity INT NOT NULL,
    price NUMERIC(10, 2) NOT NULL
);

WITH new_customers AS(
	INSERT INTO customer(name, email)
	VALUES
	('Ana Prado', 'anaprado5@test.com'),
	('Bulma', 'bulma@test.com'),
	('Fernando', 'fernando@test.com')
	RETURNING id, name
),
new_orders AS (
	INSERT INTO orders(customer_id, created_at, total)
	SELECT
		c.id,
		NOW() - (N * INTERVAL '1 day'),
		150.00
	FROM new_customers c
	CROSS JOIN LATERAL generate_series(
		1,
		CASE
			WHEN c.name = 'Ana Prado' THEN 5
			WHEN c.name = 'Bulma' THEN 50
			WHEN c.name = 'Fernando' THEN 100
		END
	) AS n
	RETURNING id
)
INSERT INTO order_item(order_id, product_name, quantity, price)
SELECT
	o.id,
	'Produto ' || p.number,
	p.number,
	p.number * 10.00
FROM new_orders o
CROSS JOIN generate_series(1, 3) AS p(number);

CREATE INDEX idx_customer_email ON customer (email);
CREATE INDEX idx_order_data ON orders (id, created_at);
CREATE INDEX idx_order_item_data ON order_item (order_id, product_name)

-- indices para as FK
CREATE INDEX idx_orders_customer_id ON orders(customer_id);
CREATE INDEX idx_order_item_order_id ON order_item(order_id);