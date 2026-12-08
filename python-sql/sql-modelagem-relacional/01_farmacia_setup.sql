-- Sistema A — Farmácia VidaPlus: estrutura e dados iniciais (SQLite)
DROP TABLE IF EXISTS lotes_estoque;
DROP TABLE IF EXISTS promocoes_temporarias;
DROP TABLE IF EXISTS medicamentos;
DROP TABLE IF EXISTS fornecedores;
DROP TABLE IF EXISTS medicamentos_v2;

CREATE TABLE medicamentos (
    id INTEGER PRIMARY KEY,
    nome TEXT NOT NULL,
    categoria TEXT NOT NULL,
    preco REAL NOT NULL,
    fabricante TEXT NOT NULL
);

CREATE TABLE fornecedores (
    id INTEGER PRIMARY KEY,
    razao_social TEXT NOT NULL,
    cnpj TEXT NOT NULL UNIQUE,
    cidade TEXT NOT NULL,
    estado TEXT NOT NULL
);

-- Sem data_validade: a coluna é criada no Exercício 3
CREATE TABLE lotes_estoque (
    id INTEGER PRIMARY KEY,
    medicamento_id INTEGER NOT NULL,
    fornecedor_id INTEGER NOT NULL,
    quantidade INTEGER NOT NULL,
    status TEXT NOT NULL,
    FOREIGN KEY (medicamento_id) REFERENCES medicamentos(id),
    FOREIGN KEY (fornecedor_id) REFERENCES fornecedores(id)
);

CREATE TABLE promocoes_temporarias (
    id INTEGER PRIMARY KEY,
    medicamento_id INTEGER NOT NULL,
    desconto_percentual REAL NOT NULL,
    data_inicio DATE NOT NULL,
    data_fim DATE NOT NULL
);

INSERT INTO medicamentos (id, nome, categoria, preco, fabricante) VALUES
    (1,  'Paracetamol 750mg',     'analgesicos',        8.50,  'FarmaBR'),
    (2,  'Ibuprofeno 600mg',      'anti-inflamatorios', 14.20, 'LabSul'),
    (3,  'Amoxicilina 500mg',     'antibioticos',       22.90, 'MediCorp'),
    (4,  'Losartana 50mg',        'genericos',          11.40, 'GenFarma'),
    (5,  'Metformina 850mg',      'genericos',          9.80,  'GenFarma'),
    (6,  'Omeprazol 20mg',        'genericos',          7.30,  'LabSul'),
    (7,  'Atenolol 25mg',         'genericos',          6.90,  'GenFarma'),
    (8,  'Sinvastatina 20mg',     'genericos',          12.10, 'MediCorp'),
    (9,  'Vitamina C 1g',         'vitaminas',          18.50, 'FarmaBR'),
    (10, 'Polivitamínico Adulto', 'vitaminas',          34.90, 'FarmaBR');

INSERT INTO fornecedores (id, razao_social, cnpj, cidade, estado) VALUES
    (1,  'DistribuiçãoFarma LTDA', '11.111.111/0001-11', 'São Paulo',      'SP'),
    (2,  'MedSupply Brasil S/A',   '22.222.222/0001-22', 'Campinas',       'SP'),
    (3,  'Atacado Saúde Norte',    '33.333.333/0001-33', 'Manaus',         'AM'),
    (4,  'Farmadistribuidora Sul', '44.444.444/0001-44', 'Curitiba',       'PR'),
    (5,  'CentralMed Logística',   '55.555.555/0001-55', 'Belo Horizonte', 'MG'),
    (17, 'DistribuiçãoFarma LTDA', '99.999.999/0001-99', 'São Paulo',      'SP');

INSERT INTO lotes_estoque (id, medicamento_id, fornecedor_id, quantidade, status) VALUES
    (1, 1, 1, 120, 'ativo'),   (2, 2, 2, 80, 'ativo'),   (3, 3, 3, 60, 'ativo'),
    (4, 4, 1, 150, 'ativo'),   (5, 5, 4, 200, 'ativo'),  (6, 6, 2, 90, 'ativo'),
    (7, 7, 5, 110, 'ativo'),   (8, 8, 1, 70, 'ativo'),   (9, 9, 3, 140, 'recolhido'),
    (10, 10, 4, 85, 'ativo');

INSERT INTO promocoes_temporarias (id, medicamento_id, desconto_percentual, data_inicio, data_fim) VALUES
    (1, 1,  15.0, '2026-04-01', '2026-04-30'),
    (2, 4,  20.0, '2026-04-01', '2026-04-30'),
    (3, 5,  10.0, '2026-04-01', '2026-04-30'),
    (4, 6,  25.0, '2026-04-01', '2026-04-30'),
    (5, 9,  30.0, '2026-04-15', '2026-04-30'),
    (6, 10, 18.0, '2026-04-15', '2026-04-30');
