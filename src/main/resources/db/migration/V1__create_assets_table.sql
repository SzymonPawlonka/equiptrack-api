CREATE TABLE assets (
                        id BIGSERIAL PRIMARY KEY,
                        name VARCHAR(255),
                        serial_number VARCHAR(255) UNIQUE NOT NULL,
                        status VARCHAR(50),
                        created_at TIMESTAMP
);