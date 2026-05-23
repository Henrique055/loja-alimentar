
CREATE DATABASE IF NOT EXISTS loja
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE loja;


--  TABELAS
-- Categorias de produtos
CREATE TABLE IF NOT EXISTS categoria (
    id   BIGINT       NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Produtos
CREATE TABLE IF NOT EXISTS produto (
    id           BIGINT         NOT NULL AUTO_INCREMENT,
    nome         VARCHAR(150)   NOT NULL,
    descricao    TEXT,
    preco        DOUBLE         NOT NULL,
    stock        INT            NOT NULL DEFAULT 0,
    categoria_id BIGINT,
    PRIMARY KEY (id),
    CONSTRAINT fk_produto_categoria
        FOREIGN KEY (categoria_id) REFERENCES categoria(id)
        ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Utilizadores (clientes e administradores)
CREATE TABLE IF NOT EXISTS utilizador (
    id       BIGINT       NOT NULL AUTO_INCREMENT,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role     VARCHAR(20)  NOT NULL DEFAULT 'USER',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Vendas
CREATE TABLE IF NOT EXISTS venda (
    id             BIGINT NOT NULL AUTO_INCREMENT,
    data           DATE   NOT NULL,
    utilizador_id  BIGINT,
    PRIMARY KEY (id),
    CONSTRAINT fk_venda_utilizador
        FOREIGN KEY (utilizador_id) REFERENCES utilizador(id)
        ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Itens de cada venda
CREATE TABLE IF NOT EXISTS item_venda (
    id         BIGINT NOT NULL AUTO_INCREMENT,
    venda_id   BIGINT NOT NULL,
    produto_id BIGINT NOT NULL,
    quantidade INT    NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_item_venda
        FOREIGN KEY (venda_id)   REFERENCES venda(id)   ON DELETE CASCADE,
    CONSTRAINT fk_item_produto
        FOREIGN KEY (produto_id) REFERENCES produto(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
--  DADOS INICIAIS
-- ============================================================

-- Categorias
INSERT INTO categoria (nome) VALUES
    ('Frutas e Legumes'),
    ('Lacticínios e Ovos'),
    ('Carnes e Pescado'),
    ('Padaria e Pastelaria'),
    ('Bebidas'),
    ('Conservas e Enlatados'),
    ('Cereais e Massas'),
    ('Snacks e Doces');

-- Produtos – Frutas e Legumes (id=1)
INSERT INTO produto (nome, descricao, preco, stock, categoria_id) VALUES
    ('Maçã Royal Gala', 'Maçã nacional, saco de 1 kg', 1.99, 150, 1),
    ('Banana', 'Banana das ilhas, cacho aprox. 1 kg', 1.49, 200, 1),
    ('Tomate Salada', 'Tomate vermelho, 500 g', 0.99, 120, 1),
    ('Cenoura', 'Cenoura fresca, saco de 1 kg', 0.89, 180, 1),
    ('Alface Iceberg', 'Alface fresca, unidade', 0.79, 90, 1);

-- Produtos – Lacticínios e Ovos (id=2)
INSERT INTO produto (nome, descricao, preco, stock, categoria_id) VALUES
    ('Leite Meio-Gordo', 'Leite UHT, 1 L', 0.75, 300, 2),
    ('Queijo Flamengo', 'Queijo flamengo fatiado, 200 g', 1.89, 80, 2),
    ('Iogurte Natural', 'Iogurte natural açucarado, pack 4 unid.', 1.29, 100, 2),
    ('Manteiga', 'Manteiga com sal, 250 g', 1.69, 70, 2),
    ('Ovos Frescos', 'Ovos categoria M, caixa de 10', 1.99, 150, 2);

-- Produtos – Carnes e Pescado (id=3)
INSERT INTO produto (nome, descricao, preco, stock, categoria_id) VALUES
    ('Peito de Frango', 'Peito de frango fresco, 500 g', 3.49, 60, 3),
    ('Carne Picada', 'Carne picada de novilho, 400 g', 3.99, 50, 3),
    ('Salmão Fresco', 'Filetes de salmão, 300 g', 5.49, 40, 3),
    ('Linguiça', 'Linguiça portuguesa, 300 g', 2.79, 75, 3),
    ('Atum em Lata', 'Atum ao natural, 120 g', 1.29, 200, 3);

-- Produtos – Padaria e Pastelaria (id=4)
INSERT INTO produto (nome, descricao, preco, stock, categoria_id) VALUES
    ('Pão de Forma', 'Pão de forma fatiado, 500 g', 1.09, 90, 4),
    ('Croissant', 'Croissant de manteiga, unidade', 0.69, 120, 4),
    ('Bolo de Arroz', 'Bolo de arroz tradicional, unidade', 0.49, 100, 4),
    ('Baguete', 'Baguete francesa crocante, unidade', 0.39, 150, 4);

-- Produtos – Bebidas (id=5)
INSERT INTO produto (nome, descricao, preco, stock, categoria_id) VALUES
    ('Água Mineral', 'Água mineral natural, 1,5 L', 0.45, 400, 5),
    ('Sumo de Laranja', 'Sumo de laranja 100%, 1 L', 1.99, 120, 5),
    ('Refrigerante Cola', 'Refrigerante cola, 1,5 L', 1.49, 180, 5),
    ('Cerveja', 'Cerveja lager, 33 cl', 0.89, 250, 5),
    ('Vinho Tinto', 'Vinho tinto regional, 75 cl', 4.99, 60, 5);

-- Produtos – Conservas e Enlatados (id=6)
INSERT INTO produto (nome, descricao, preco, stock, categoria_id) VALUES
    ('Tomate Pelado', 'Tomate pelado em lata, 400 g', 0.69, 200, 6),
    ('Feijão Cozido', 'Feijão encarnado cozido, 400 g', 0.79, 150, 6),
    ('Milho Doce', 'Milho doce em lata, 340 g', 0.89, 130, 6);

-- Produtos – Cereais e Massas (id=7)
INSERT INTO produto (nome, descricao, preco, stock, categoria_id) VALUES
    ('Esparguete', 'Esparguete n.º 5, 500 g', 0.79, 200, 7),
    ('Arroz Agulha', 'Arroz agulha tipo 1, 1 kg', 0.99, 180, 7),
    ('Flocos de Aveia', 'Flocos de aveia integrais, 500 g', 1.49, 90, 7),
    ('Corn Flakes', 'Cereais de milho, 375 g', 2.29, 70, 7);

-- Produtos – Snacks e Doces (id=8)
INSERT INTO produto (nome, descricao, preco, stock, categoria_id) VALUES
    ('Batatas Fritas', 'Batatas fritas sabor sal, 150 g', 1.19, 160, 8),
    ('Chocolate de Leite', 'Tablete de chocolate de leite, 100 g', 1.49, 130, 8),
    ('Bolachas Maria', 'Bolachas Maria, 200 g', 0.69, 200, 8),
    ('Gomas', 'Gomas sortidas, 100 g', 0.99, 110, 8);


INSERT INTO utilizador (username, password, role) VALUES
    ('admin', '$2b$10$yu72QaZYWLJdtbA3yrR/hugLP.kN4MT4rbDfkQylkSrDnA0v5K.TG', 'ADMIN'),
    ('joao',  '$2b$10$M297xf8w1XT6MJOBqKoZ0eQTX1.RZ57cQKEUiduiLW9DfkHspBvNy', 'USER'),
    ('maria', '$2b$10$M297xf8w1XT6MJOBqKoZ0eQTX1.RZ57cQKEUiduiLW9DfkHspBvNy', 'USER');

-- ============================================================
--  VENDAS DE EXEMPLO
-- ============================================================

INSERT INTO venda (data, utilizador_id) VALUES
    ('2026-05-01', 2),
    ('2026-05-03', 3),
    ('2026-05-10', 2),
    ('2026-05-15', 3),
    ('2026-05-20', 2);

-- Itens da venda 1 (joao, 2026-05-01)
INSERT INTO item_venda (venda_id, produto_id, quantidade) VALUES
    (1, 1,  2),   -- Maçã Royal Gala x2
    (1, 6,  3),   -- Leite Meio-Gordo x3
    (1, 17, 1);   -- Pão de Forma x1

-- Itens da venda 2 (maria, 2026-05-03)
INSERT INTO item_venda (venda_id, produto_id, quantidade) VALUES
    (2, 11, 1),   -- Peito de Frango x1
    (2, 25, 2),   -- Arroz Agulha x2
    (2, 21, 4);   -- Água Mineral x4

-- Itens da venda 3 (joao, 2026-05-10)
INSERT INTO item_venda (venda_id, produto_id, quantidade) VALUES
    (3, 10, 2),   -- Ovos Frescos x2
    (3, 7,  1),   -- Queijo Flamengo x1
    (3, 32, 3);   -- Bolachas Maria x3

-- Itens da venda 4 (maria, 2026-05-15)
INSERT INTO item_venda (venda_id, produto_id, quantidade) VALUES
    (4, 13, 1),   -- Salmão Fresco x1
    (4, 22, 2),   -- Sumo de Laranja x2
    (4, 31, 1);   -- Chocolate de Leite x1

-- Itens da venda 5 (joao, 2026-05-20)
INSERT INTO item_venda (venda_id, produto_id, quantidade) VALUES
    (5, 2,  3),   -- Banana x3
    (5, 8,  2),   -- Iogurte Natural x2
    (5, 24, 1),   -- Milho Doce x1
    (5, 29, 2);   -- Flocos de Aveia x2


