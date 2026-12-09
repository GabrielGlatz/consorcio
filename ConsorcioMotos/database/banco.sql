CREATE DATABASE IF NOT EXISTS consorcio_motos
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE consorcio_motos;

CREATE TABLE clientes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    telefone VARCHAR(20),
    email VARCHAR(120),
    endereco VARCHAR(255),
    data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ativo BOOLEAN DEFAULT TRUE
);

CREATE TABLE motos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    marca VARCHAR(80) NOT NULL,
    modelo VARCHAR(100) NOT NULL,
    ano INT,
    cor VARCHAR(50),
    valor DECIMAL(12,2) NOT NULL,
    quantidade INT DEFAULT 0,
    ativo BOOLEAN DEFAULT TRUE
);

CREATE TABLE contratos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cliente_id BIGINT NOT NULL,
    moto_id BIGINT NOT NULL,
    data_contrato DATE NOT NULL,
    valor_moto DECIMAL(12,2) NOT NULL,
    entrada DECIMAL(12,2) DEFAULT 0,
    quantidade_parcelas INT NOT NULL,
    valor_parcela DECIMAL(12,2) NOT NULL,
    valor_total DECIMAL(12,2) NOT NULL,
    dia_vencimento INT NOT NULL,
    status VARCHAR(20) DEFAULT 'ATIVO',
    observacao TEXT,
    FOREIGN KEY (cliente_id) REFERENCES clientes(id),
    FOREIGN KEY (moto_id) REFERENCES motos(id)
);

CREATE TABLE parcelas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    contrato_id BIGINT NOT NULL,
    numero INT NOT NULL,
    data_vencimento DATE NOT NULL,
    valor DECIMAL(12,2) NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDENTE',
    FOREIGN KEY (contrato_id) REFERENCES contratos(id),
    UNIQUE (contrato_id, numero)
);

CREATE TABLE pagamentos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    parcela_id BIGINT NOT NULL,
    data_pagamento DATETIME DEFAULT CURRENT_TIMESTAMP,
    valor_pago DECIMAL(12,2) NOT NULL,
    forma_pagamento VARCHAR(30),
    observacao VARCHAR(255),
    FOREIGN KEY (parcela_id) REFERENCES parcelas(id)
);

CREATE TABLE usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    login VARCHAR(50) NOT NULL UNIQUE,
    senha_hash VARCHAR(255) NOT NULL,
    ativo BOOLEAN DEFAULT TRUE
);

CREATE INDEX idx_parcelas_vencimento
ON parcelas(data_vencimento);

CREATE INDEX idx_parcelas_status
ON parcelas(status);

CREATE INDEX idx_contratos_cliente
ON contratos(cliente_id);

CREATE INDEX idx_pagamentos_parcela
ON pagamentos(parcela_id);