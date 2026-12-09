
-- =========================================
-- SISTEMA DE CONSORCIO DE MOTOS
-- MODULO DE CONTRATOS E SORTEIOS
-- =========================================

-- 1. CONTRATOS
CREATE TABLE IF NOT EXISTS contratos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cliente_id BIGINT NOT NULL,
    moto_id BIGINT NOT NULL,

    valor_total DECIMAL(12,2) NOT NULL,
    quantidade_parcelas INT NOT NULL,
    valor_parcela DECIMAL(12,2) NOT NULL,

    data_contrato DATE NOT NULL,
    dia_vencimento INT NOT NULL,

    situacao ENUM(
        'ATIVO',
        'ENCERRADO',
        'CANCELADO'
    ) DEFAULT 'ATIVO',

    situacao_contemplacao ENUM(
        'NAO_CONTEMPLADO',
        'CONTEMPLADO'
    ) DEFAULT 'NAO_CONTEMPLADO',

    modalidade_recebimento ENUM(
        'MOTO',
        'DINHEIRO'
    ) DEFAULT NULL,

    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_contrato_cliente
        FOREIGN KEY (cliente_id)
        REFERENCES clientes(id),

    CONSTRAINT fk_contrato_moto
        FOREIGN KEY (moto_id)
        REFERENCES motos(id)
);

-- 2. PARCELAS
CREATE TABLE IF NOT EXISTS parcelas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    contrato_id BIGINT NOT NULL,

    numero_parcela INT NOT NULL,
    valor DECIMAL(12,2) NOT NULL,

    data_vencimento DATE NOT NULL,
    data_pagamento DATE DEFAULT NULL,

    situacao ENUM(
        'PENDENTE',
        'PAGA',
        'ATRASADA'
    ) DEFAULT 'PENDENTE',

    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_parcela_contrato
        FOREIGN KEY (contrato_id)
        REFERENCES contratos(id),

    UNIQUE KEY uk_contrato_parcela (
        contrato_id,
        numero_parcela
    )
);

-- 3. SORTEIOS
CREATE TABLE IF NOT EXISTS sorteios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    data_sorteio DATE NOT NULL,
    descricao VARCHAR(255),

    quantidade_contemplados INT DEFAULT 6,

    situacao ENUM(
        'PROGRAMADO',
        'REALIZADO',
        'CANCELADO'
    ) DEFAULT 'PROGRAMADO',

    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 4. CONTEMPLACOES
CREATE TABLE IF NOT EXISTS contemplacoes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    sorteio_id BIGINT NOT NULL,
    contrato_id BIGINT NOT NULL,

    ordem_sorteio INT NOT NULL,
    mes_previsto DATE NOT NULL,

    modalidade ENUM(
        'MOTO',
        'DINHEIRO'
    ) DEFAULT NULL,

    valor_bruto DECIMAL(12,2) DEFAULT NULL,
    tipo_taxa ENUM(
        'PERCENTUAL',
        'FIXA'
    ) DEFAULT NULL,

    taxa_aplicada DECIMAL(12,2) DEFAULT NULL,
    valor_desconto DECIMAL(12,2) DEFAULT NULL,
    valor_liquido DECIMAL(12,2) DEFAULT NULL,

    situacao ENUM(
        'PENDENTE',
        'APROVADA',
        'ENTREGUE',
        'PAGA'
    ) DEFAULT 'PENDENTE',

    data_conclusao DATE DEFAULT NULL,

    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_contemplacao_sorteio
        FOREIGN KEY (sorteio_id)
        REFERENCES sorteios(id),

    CONSTRAINT fk_contemplacao_contrato
        FOREIGN KEY (contrato_id)
        REFERENCES contratos(id),

    UNIQUE KEY uk_sorteio_contrato (
        sorteio_id,
        contrato_id
    ),

    UNIQUE KEY uk_sorteio_ordem (
        sorteio_id,
        ordem_sorteio
    )
);

-- 5. CONFIGURACOES
CREATE TABLE IF NOT EXISTS configuracoes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    tipo_taxa ENUM(
        'PERCENTUAL',
        'FIXA'
    ) NOT NULL DEFAULT 'PERCENTUAL',

    valor_taxa DECIMAL(12,2) NOT NULL DEFAULT 0,

    atualizado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);

-- Configuracao inicial: taxa de 0%
INSERT INTO configuracoes (tipo_taxa, valor_taxa)
SELECT 'PERCENTUAL', 0
WHERE NOT EXISTS (
    SELECT 1 FROM configuracoes
);
