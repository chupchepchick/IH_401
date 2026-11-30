CREATE TABLE IF NOT EXISTS administrators (
                                              id BIGSERIAL PRIMARY KEY,
                                              full_name VARCHAR(150),
    email VARCHAR(150)
    );
ALTER TABLE administrators ADD COLUMN IF NOT EXISTS full_name VARCHAR(150);

CREATE TABLE IF NOT EXISTS clients (
                                       id BIGSERIAL PRIMARY KEY,
                                       first_name VARCHAR(100),
    last_name VARCHAR(100),
    email VARCHAR(150),
    is_blocked BOOLEAN DEFAULT FALSE
    );
ALTER TABLE clients ADD COLUMN IF NOT EXISTS email VARCHAR(150);
ALTER TABLE clients ADD COLUMN IF NOT EXISTS is_blocked BOOLEAN DEFAULT FALSE;

CREATE TABLE IF NOT EXISTS products (
                                        id BIGSERIAL PRIMARY KEY,
                                        title VARCHAR(200),
    description TEXT,
    price DECIMAL(10, 2),
    stock INT,
    administrator_id BIGINT
    );
ALTER TABLE products ADD COLUMN IF NOT EXISTS administrator_id BIGINT;

CREATE TABLE IF NOT EXISTS orders (
                                      id BIGSERIAL PRIMARY KEY,
                                      client_id BIGINT,
                                      created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                      total_amount DECIMAL(10, 2),
    status VARCHAR(30)
    );
ALTER TABLE orders ADD COLUMN IF NOT EXISTS created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;

CREATE TABLE IF NOT EXISTS order_products (
                                              id BIGSERIAL PRIMARY KEY,
                                              order_id BIGINT,
                                              product_id BIGINT,
                                              quantity INT,
                                              unit_price DECIMAL(10, 2)
    );

CREATE TABLE IF NOT EXISTS blacklist (
                                         id BIGSERIAL PRIMARY KEY,
                                         client_id BIGINT,
                                         administrator_id BIGINT,
                                         reason VARCHAR(255),
    blocked_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );
ALTER TABLE blacklist ADD COLUMN IF NOT EXISTS administrator_id BIGINT;
ALTER TABLE blacklist ADD COLUMN IF NOT EXISTS blocked_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;