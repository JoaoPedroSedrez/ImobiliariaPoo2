CREATE DATABASE IF NOT EXISTS imobiliaria;
USE imobiliaria;

-- Tabela de Imóveis
CREATE TABLE IMOVEL (
    id_imovel BIGINT AUTO_INCREMENT PRIMARY KEY,
    endereco VARCHAR(255) NOT NULL,
    tipo VARCHAR(50) NOT NULL, -- Casa, Apartamento, Sala Comercial, etc.
    quartos INT NOT NULL,
    banheiros INT NOT NULL,
    area DECIMAL(10,2) NOT NULL, -- Área em m²
    valor_aluguel DECIMAL(10,2) NOT NULL,
    descricao TEXT,
    status VARCHAR(20) NOT NULL DEFAULT 'DISPONIVEL', -- DISPONIVEL, ALUGADO, MANUTENCAO
    data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_status (status),
    INDEX idx_tipo (tipo),
    INDEX idx_valor (valor_aluguel)
);

-- Tabela de Clientes
CREATE TABLE CLIENTE (
     id_cliente BIGINT AUTO_INCREMENT PRIMARY KEY,
     nome VARCHAR(100) NOT NULL,
     cpf VARCHAR(14) NOT NULL UNIQUE,
     email VARCHAR(100) NOT NULL,
     telefone VARCHAR(20) NOT NULL,
     endereco VARCHAR(255) NOT NULL,
     profissao VARCHAR(100),
     estado_civil VARCHAR(20),
     data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
     INDEX idx_cpf (cpf),
     INDEX idx_nome (nome),
     INDEX idx_email (email)
);

-- Tabela de Contratos
CREATE TABLE CONTRATO (
      id_contrato BIGINT AUTO_INCREMENT PRIMARY KEY,
      id_cliente BIGINT NOT NULL,
      id_imovel BIGINT NOT NULL,
      valor_aluguel DECIMAL(10,2) NOT NULL,
      data_inicio DATE NOT NULL,
      data_fim DATE NOT NULL,
      dia_vencimento INT NOT NULL, -- Dia do mês para vencimento
      observacoes TEXT,
      status VARCHAR(20) NOT NULL DEFAULT 'ATIVO', -- ATIVO, FINALIZADO, RESCINDIDO
      data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    -- Chaves estrangeiras
      FOREIGN KEY (id_cliente) REFERENCES CLIENTE(id_cliente),
      FOREIGN KEY (id_imovel) REFERENCES IMOVEL(id_imovel),

    -- Índices para otimização
      INDEX idx_cliente (id_cliente),
      INDEX idx_imovel (id_imovel),
      INDEX idx_status (status),
      INDEX idx_data_fim (data_fim),
      INDEX idx_data_inicio (data_inicio)
);

-- Inserir alguns dados de exemplo para teste
INSERT INTO IMOVEL (endereco, tipo, quartos, banheiros, area, valor_aluguel, descricao, status) VALUES
('Rua das Flores, 123 - Centro', 'Casa', 3, 2, 120.50, 1500.00, 'Casa ampla com quintal', 'DISPONIVEL'),
('Av. Paulista, 456 - Apto 101', 'Apartamento', 2, 1, 65.00, 2200.00, 'Apartamento moderno no centro', 'DISPONIVEL'),
('Rua Comercial, 789', 'Sala Comercial', 0, 1, 45.00, 800.00, 'Sala comercial bem localizada', 'DISPONIVEL'),
('Rua dos Sonhos, 321', 'Casa', 4, 3, 180.00, 2800.00, 'Casa de alto padrão', 'ALUGADO'),
('Rua da Paz, 654 - Apto 205', 'Apartamento', 1, 1, 40.00, 1200.00, 'Apartamento compacto', 'DISPONIVEL');

INSERT INTO CLIENTE (nome, cpf, email, telefone, endereco, profissao, estado_civil) VALUES
('João Silva Santos', '123.456.789-01', 'joao.silva@email.com', '(11) 98765-4321', 'Rua A, 100', 'Engenheiro', 'Casado'),
('Maria Oliveira Costa', '987.654.321-02', 'maria.costa@email.com', '(11) 91234-5678', 'Rua B, 200', 'Professora', 'Solteira'),
('Pedro Souza Lima', '456.789.123-03', 'pedro.lima@email.com', '(11) 95555-1234', 'Rua C, 300', 'Médico', 'Casado'),
('Ana Paula Santos', '789.123.456-04', 'ana.santos@email.com', '(11) 97777-8888', 'Rua D, 400', 'Advogada', 'Divorciada'),
('Carlos Eduardo Silva', '321.654.987-05', 'carlos.silva@email.com', '(11) 94444-3333', 'Rua E, 500', 'Contador', 'Solteiro');

INSERT INTO CONTRATO (id_cliente, id_imovel, valor_aluguel, data_inicio, data_fim, dia_vencimento, observacoes, status) VALUES
(1, 4, 2800.00, '2024-01-15', '2025-01-14', 15, 'Contrato de 12 meses', 'ATIVO'),
(2, 2, 2200.00, '2023-06-01', '2024-05-31', 5, 'Contrato renovado', 'FINALIZADO'),
(3, 1, 1500.00, '2024-03-01', '2025-02-28', 1, 'Primeiro contrato', 'ATIVO'),
(1, 3, 800.00, '2023-08-15', '2024-08-14', 15, 'Sala para consultório', 'ATIVO'),
(4, 5, 1200.00, '2024-07-01', '2025-06-30', 10, 'Apartamento compacto', 'ATIVO');

-- Trigger para atualizar status do imóvel quando contrato é criado
DELIMITER //
CREATE TRIGGER tr_contrato_insert
    AFTER INSERT ON CONTRATO
    FOR EACH ROW
BEGIN
    IF NEW.status = 'ATIVO' THEN
    UPDATE IMOVEL SET status = 'ALUGADO' WHERE id_imovel = NEW.id_imovel;
END IF;
END;//
DELIMITER ;

-- Trigger para atualizar status do imóvel quando contrato é finalizado/rescindido
DELIMITER //
CREATE TRIGGER tr_contrato_update
    AFTER UPDATE ON CONTRATO
    FOR EACH ROW
BEGIN
    IF OLD.status = 'ATIVO' AND NEW.status IN ('FINALIZADO', 'RESCINDIDO') THEN
    UPDATE IMOVEL SET status = 'DISPONIVEL' WHERE id_imovel = NEW.id_imovel;
    ELSEIF OLD.status IN ('FINALIZADO', 'RESCINDIDO') AND NEW.status = 'ATIVO' THEN
    UPDATE IMOVEL SET status = 'ALUGADO' WHERE id_imovel = NEW.id_imovel;
END IF;
END;//
DELIMITER ;

-- View para facilitar consultas com dados completos
CREATE VIEW vw_contratos_completos AS
SELECT
    c.id_contrato,
    cl.nome as nome_cliente,
    cl.cpf as cpf_cliente,
    cl.telefone as telefone_cliente,
    i.endereco as endereco_imovel,
    i.tipo as tipo_imovel,
    c.valor_aluguel,
    c.data_inicio,
    c.data_fim,
    c.dia_vencimento,
    c.status,
    DATEDIFF(c.data_fim, CURDATE()) as dias_para_vencimento
FROM CONTRATO c
     INNER JOIN CLIENTE cl ON c.id_cliente = cl.id_cliente
     INNER JOIN IMOVEL i ON c.id_imovel = i.id_imovel;

-- Verificar se tudo foi criado corretamente
SHOW TABLES;

-- Verificar dados inseridos
SELECT 'IMOVEIS' as tabela, COUNT(*) as total FROM IMOVEL
UNION ALL
SELECT 'CLIENTES' as tabela, COUNT(*) as total FROM CLIENTE
UNION ALL
SELECT 'CONTRATOS' as tabela, COUNT(*) as total FROM CONTRATO;






