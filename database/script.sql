-- Sistema Clínica Vida+

-- Autor: Paulo Henrique Santos

-- Banco: MySQL

-- Script de criação do banco de dados


DROP DATABASE IF EXISTS clinica;

CREATE DATABASE clinica;

USE clinica;

-- TABELA PACIENTE

CREATE TABLE paciente (
    cpf VARCHAR(14) PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    endereco VARCHAR(200),
    contato VARCHAR(30),
    plano_saude VARCHAR(100)
);

-- TABELA MÉDICO

CREATE TABLE medico (
    crm VARCHAR(20) PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    especialidade VARCHAR(100),
    contato VARCHAR(30),
    senha VARCHAR(255) NOT NULL
);

-- TABELA MEDICAMENTO

CREATE TABLE medicamento (
    codigo INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    dosagem INT,
    tipo_dosagem VARCHAR(30),
    descricao TEXT,
    observacao TEXT
);

-- TABELA CONSULTA

CREATE TABLE consulta (
    codigo INT AUTO_INCREMENT PRIMARY KEY,
    data_hora DATETIME NOT NULL,
    data_hora_volta DATETIME,
    observacao TEXT,
    cpf_paciente VARCHAR(14),
    crm_medico VARCHAR(20),

    FOREIGN KEY (cpf_paciente)
        REFERENCES paciente(cpf),

    FOREIGN KEY (crm_medico)
        REFERENCES medico(crm)
);

-- TABELA PRONTUÁRIO

CREATE TABLE prontuario (
    codigo INT AUTO_INCREMENT PRIMARY KEY,
    descricao TEXT,
    observacao TEXT,
    consulta_id INT UNIQUE,

    FOREIGN KEY (consulta_id)
        REFERENCES consulta(codigo)
);

-- TABELA RECEITUÁRIO

CREATE TABLE receituario (
    codigo INT AUTO_INCREMENT PRIMARY KEY,
    observacao TEXT,
    prontuario_id INT UNIQUE,

    FOREIGN KEY (prontuario_id)
        REFERENCES prontuario(codigo)
);

-- TABELA ITEM RECEITUÁRIO

CREATE TABLE item_receituario (
    codigo INT AUTO_INCREMENT PRIMARY KEY,
    receituario_id INT NOT NULL,
    medicamento_id INT NOT NULL,
    dosagem INT,
    intervalo_entre_doses INT,
    observacao TEXT,

    FOREIGN KEY (receituario_id)
        REFERENCES receituario(codigo),

    FOREIGN KEY (medicamento_id)
        REFERENCES medicamento(codigo)
);

-- DADOS DE TESTE

INSERT INTO medico (crm, nome, especialidade, contato, senha)
VALUES
('CRM001', 'João Silva', 'Cardiologia', '(81)99999-1111', '123456'),
('CRM002', 'Ana Costa', 'Pediatria', '(81)99999-2222', '123456');

INSERT INTO paciente (cpf, nome, endereco, contato, plano_saude)
VALUES
('11111111111', 'Maria Oliveira', 'Rua A, Recife', '(81)98888-1111', 'Unimed'),
('22222222222', 'Carlos Souza', 'Rua B, Recife', '(81)98888-2222', 'Hapvida');

INSERT INTO medicamento (nome, dosagem, tipo_dosagem, descricao, observacao)
VALUES
('Paracetamol', 500, 'mg', 'Analgésico', NULL),
('Amoxicilina', 500, 'mg', 'Antibiótico', NULL),
('Ibuprofeno', 400, 'mg', 'Anti-inflamatório', NULL);

INSERT INTO consulta
(data_hora, data_hora_volta, observacao, cpf_paciente, crm_medico)
VALUES
('2026-07-10 09:00:00', '2026-07-24 09:00:00',
'Primeira consulta', '11111111111', 'CRM001'),

('2026-07-11 14:30:00', NULL,
'Retorno', '22222222222', 'CRM002');

INSERT INTO prontuario
(descricao, observacao, consulta_id)
VALUES
('Paciente apresentou melhora.',
'Continuar acompanhamento.',
1);

INSERT INTO receituario
(observacao, prontuario_id)
VALUES
('Receita da consulta.',1);

INSERT INTO item_receituario
(receituario_id, medicamento_id, dosagem,
intervalo_entre_doses, observacao)
VALUES
(1,1,1,8,'Após as refeições'),
(1,2,1,12,'Durante 7 dias');