CREATE TABLE produto (
                         id        BINARY(16)     NOT NULL,
                         nome      VARCHAR(255),
                         descricao VARCHAR(255),
                         preco     DECIMAL(10, 2),
                         categoria VARCHAR(255),
                         PRIMARY KEY (id)
);