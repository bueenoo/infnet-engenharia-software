-- Sistema A — Farmácia VidaPlus: exercícios 1 a 8 (DML e DDL)

-- Exercício 1 — Cadastro de novo medicamento (o id é gerado pelo banco)
INSERT INTO medicamentos (nome, categoria, preco, fabricante)
VALUES ('Dipirona Sódica 500mg', 'analgesicos', 12.90, 'LabVida');

-- Exercício 2 — Remoção do fornecedor duplicado (só o id 17)
DELETE FROM fornecedores
WHERE id = 17;

-- Exercício 3 — Nova coluna de validade, opcional por enquanto
ALTER TABLE lotes_estoque
ADD COLUMN data_validade DATE;

-- Carga das validades usadas no Exercício 5 (dados do enunciado)
UPDATE lotes_estoque SET data_validade = CASE id
    WHEN 1 THEN '2024-12-31' WHEN 2 THEN '2025-06-30' WHEN 3 THEN '2027-08-15'
    WHEN 4 THEN '2024-09-20' WHEN 5 THEN '2027-03-10' WHEN 6 THEN '2025-01-15'
    WHEN 7 THEN '2028-05-01' WHEN 8 THEN '2024-07-30' WHEN 9 THEN '2025-04-12'
    WHEN 10 THEN '2027-11-20' END;

-- Exercício 4 — Reajuste de 5% só nos genéricos
UPDATE medicamentos
SET preco = ROUND(preco * 1.05, 2)
WHERE categoria = 'genericos';

-- Exercício 5 — Lotes ativos vencidos passam a 'vencido' (data de hoje dinâmica)
UPDATE lotes_estoque
SET status = 'vencido'
WHERE status = 'ativo'
  AND data_validade < CURRENT_DATE;

-- Exercício 6 — Esvaziar promoções mantendo a estrutura
-- O objetivo é limpar os dados mas manter a estrutura (colunas e tipos) para a próxima
-- campanha; por isso DELETE FROM. O DROP TABLE é destrutivo: apaga as linhas e a tabela.
DELETE FROM promocoes_temporarias;

-- Exercício 7 — Descontinuar a tabela de promoções
-- No Ex. 6 o DELETE apagou só o conteúdo e a tabela ficou para a próxima campanha.
-- Agora a tabela não tem mais uso, então ela inteira sai do banco com DROP TABLE.
DROP TABLE promocoes_temporarias;

-- Exercício 8 — Reestruturação com princípio ativo obrigatório
-- Passo 1: nova tabela com a coluna obrigatória
CREATE TABLE medicamentos_v2 (
    id INTEGER PRIMARY KEY,
    nome TEXT NOT NULL,
    categoria TEXT NOT NULL,
    preco REAL NOT NULL,
    fabricante TEXT NOT NULL,
    principio_ativo TEXT NOT NULL
);
-- Passo 2: copiar os registros com valor provisório
INSERT INTO medicamentos_v2 (id, nome, categoria, preco, fabricante, principio_ativo)
SELECT id, nome, categoria, preco, fabricante, 'a definir'
FROM medicamentos;
-- Passo 3: descartar a tabela antiga
-- Obs.: lotes_estoque referencia medicamentos; com chaves estrangeiras ativas seria preciso
-- recriar lotes_estoque apontando para medicamentos_v2 antes deste DROP.
DROP TABLE medicamentos;
