-- Sistema B — StreamCast: estrutura e dados iniciais (SQLite)
DROP TABLE IF EXISTS inscricoes;
DROP TABLE IF EXISTS episodios;
DROP TABLE IF EXISTS recomendacoes_temporarias;
DROP TABLE IF EXISTS podcasts;

CREATE TABLE podcasts (
    id INTEGER PRIMARY KEY,
    titulo TEXT NOT NULL,
    categoria TEXT NOT NULL,
    total_reproducoes INTEGER NOT NULL,
    faixa_audiencia TEXT
);

CREATE TABLE episodios (
    id INTEGER PRIMARY KEY,
    podcast_id INTEGER NOT NULL,
    titulo TEXT NOT NULL,
    data_lancamento DATE NOT NULL,
    status TEXT NOT NULL,
    FOREIGN KEY (podcast_id) REFERENCES podcasts(id)
);

CREATE TABLE inscricoes (
    id INTEGER PRIMARY KEY,
    assinante_id INTEGER NOT NULL,
    podcast_id INTEGER NOT NULL,
    data_inscricao DATE NOT NULL,
    status TEXT NOT NULL,
    data_cancelamento DATE,
    FOREIGN KEY (podcast_id) REFERENCES podcasts(id)
);

CREATE TABLE recomendacoes_temporarias (
    id INTEGER PRIMARY KEY,
    assinante_id INTEGER NOT NULL,
    podcast_id INTEGER NOT NULL,
    score REAL NOT NULL
);

INSERT INTO podcasts (id, titulo, categoria, total_reproducoes, faixa_audiencia) VALUES
    (1,  'História em Cena',      'historia',   87500,  NULL),
    (2,  'Códigos do Dia',        'tecnologia', 42300,  NULL),
    (3,  'Café com Filosofia',    'filosofia',  650,    NULL),
    (4,  'Mentes Curiosas',       'ciencia',    128400, NULL),
    (5,  'Vida em Versos',        'literatura', 890,    NULL),
    (6,  'Sintonia Independente', 'musica',     15600,  NULL),
    (7,  'Crônicas Urbanas',      'cronica',    310,    NULL),
    (8,  'Mercados em Movimento', 'economia',   33200,  NULL),
    (9,  'Esporte sem Filtro',    'esportes',   72800,  NULL),
    (10, 'Mundo dos Games',       'games',      54100,  NULL),
    (11, 'Saúde na Prática',      'saude',      21900,  NULL),
    (12, 'Vozes da Floresta',     'natureza',   4500,   NULL);

INSERT INTO episodios (id, podcast_id, titulo, data_lancamento, status) VALUES
    (101, 1,  'A Queda do Império Romano',      '2025-08-10', 'publicado'),
    (102, 1,  'Mulheres na Revolução Francesa', '2025-09-12', 'publicado'),
    (103, 2,  'Introdução ao Rust',             '2025-10-05', 'publicado'),
    (104, 2,  'Padrões de Projeto na Prática',  '2025-11-20', 'rascunho'),
    (105, 3,  'Kant e a Razão Pura',            '2025-06-15', 'publicado'),
    (287, 6,  'Como começar no jardinagem',     '2026-03-22', 'publicado'),
    (288, 7,  'Esquinas que Cantam',            '2026-04-01', 'rascunho'),
    (289, 8,  'Inflação e Juros em 2026',       '2026-04-10', 'rascunho'),
    (290, 11, 'Sono e Produtividade',           '2027-08-15', 'rascunho'),
    (291, 4,  'Como o Cérebro Aprende',         '2026-02-18', 'arquivado'),
    (292, 9,  'Vestiário Aberto',               '2026-04-05', 'rascunho');

INSERT INTO inscricoes (id, assinante_id, podcast_id, data_inscricao, status, data_cancelamento) VALUES
    (1,  1001, 1,  '2023-06-12', 'ativa',     NULL),
    (2,  1002, 2,  '2024-01-08', 'cancelada', '2025-02-15'),
    (3,  1003, 4,  '2022-11-30', 'cancelada', '2023-01-20'),
    (4,  1004, 6,  '2024-05-22', 'ativa',     NULL),
    (5,  1005, 1,  '2023-09-10', 'cancelada', '2025-03-08'),
    (6,  1006, 9,  '2024-12-01', 'pausada',   NULL),
    (7,  1007, 8,  '2022-04-18', 'cancelada', '2022-12-30'),
    (8,  1008, 11, '2025-07-15', 'ativa',     NULL),
    (9,  1009, 2,  '2023-02-28', 'cancelada', '2025-01-25'),
    (10, 1010, 4,  '2024-03-14', 'cancelada', '2024-06-10');

INSERT INTO recomendacoes_temporarias (id, assinante_id, podcast_id, score) VALUES
    (1, 1001, 4,  0.92), (2, 1001, 9,  0.81), (3, 1002, 2,  0.88),
    (4, 1004, 10, 0.74), (5, 1006, 6,  0.69), (6, 1008, 11, 0.95);
