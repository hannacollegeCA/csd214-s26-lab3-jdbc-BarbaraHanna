CREATE TABLE IF NOT EXISTS moisturizers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    product_id VARCHAR(36) NOT NULL,
    skin_type VARCHAR(100),
    price DOUBLE,
    oil_free BOOLEAN,
    copies INT,
    UNIQUE (product_id)
    );

CREATE TABLE IF NOT EXISTS tires (
    id INT AUTO_INCREMENT PRIMARY KEY,
    product_id VARCHAR(36) NOT NULL,
    manufacturer VARCHAR(255),
    price DOUBLE,
    diameter INT,
    copies INT,
    UNIQUE (product_id)
    );
