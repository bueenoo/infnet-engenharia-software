-- Sistema B — StreamCast: exercícios 9 a 16 (DML e DDL)

-- Exercício 9 — Quatro episódios numa única instrução (ids gerados pelo banco)
INSERT INTO episodios (podcast_id, titulo, data_lancamento, status) VALUES
    (12, 'Sons da Mata ao Amanhecer',      '2026-04-10', 'publicado'),
    (12, 'Encontro com os Ribeirinhos',    '2026-04-17', 'publicado'),
    (12, 'A Lenda do Boto-Cor-de-Rosa',    '2026-04-24', 'rascunho'),
    (12, 'O Silêncio da Floresta à Noite', '2026-05-01', 'rascunho');

-- Exercício 10 — Correção do título só do episódio 287
UPDATE episodios
SET titulo = 'Como começar na jardinagem'
WHERE id = 287;

-- Exercício 11 — Rascunhos cuja data já chegou (inclusive hoje) viram 'publicado'
UPDATE episodios
SET status = 'publicado'
WHERE status = 'rascunho'
  AND data_lancamento <= CURRENT_DATE;

-- Exercício 12 — Remove cancelamentos do 1º trimestre de 2025
DELETE FROM inscricoes
WHERE status = 'cancelada'
  AND strftime('%Y-%m', data_cancelamento) IN ('2025-01', '2025-02', '2025-03');

-- Exercício 13 — Faixa de audiência numa única instrução
UPDATE podcasts
SET faixa_audiencia = CASE
    WHEN total_reproducoes < 1000 THEN 'nicho'
    WHEN total_reproducoes BETWEEN 1000 AND 49999 THEN 'medio'
    ELSE 'popular'
END;

-- Exercício 14 — Retenção de 2 anos: contagem prévia e remoção com o mesmo critério
SELECT COUNT(*) AS total_a_remover
FROM inscricoes
WHERE status = 'cancelada'
  AND data_cancelamento < date('now', '-2 years');

DELETE FROM inscricoes
WHERE status = 'cancelada'
  AND data_cancelamento < date('now', '-2 years');

-- Exercício 15 — Fim de ciclo semanal x descontinuação
-- Cenário 1: DELETE FROM esvazia o conteúdo e garante que o job da próxima semana
-- encontre a tabela pronta para receber novos dados.
DELETE FROM recomendacoes_temporarias;
-- Cenário 2: DROP TABLE, porque a tabela não terá mais uso; remove-la por completo
-- deixa o banco limpo, sem tabelas desnecessárias.
DROP TABLE recomendacoes_temporarias;

-- Exercício 16 — Rotina de manutenção trimestral
-- Etapa 1 (inserção): o podcast ainda não existe, então é um INSERT
INSERT INTO podcasts (titulo, categoria, total_reproducoes, faixa_audiencia)
VALUES ('Cidades Invisíveis', 'urbanismo', 0, NULL);

-- Etapa 2 (atualização): os episódios já existem, só muda o status, então é um UPDATE
UPDATE episodios
SET status = 'arquivado'
WHERE status = 'rascunho'
  AND data_lancamento < date('now', '-6 months');

-- Etapa 3 (remoção): registros antigos saem pela regra de 3 anos, então é um DELETE
DELETE FROM inscricoes
WHERE status = 'cancelada'
  AND data_cancelamento < date('now', '-3 years');
