CREATE TABLE registro (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    timestamp DATETIME NOT NULL,
    datos VARCHAR(500) NOT NULL,
    prev_hash VARCHAR(64) NOT NULL,
    hash_actual VARCHAR(64) NOT NULL
);

