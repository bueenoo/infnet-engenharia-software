# Python e SQL — Bloco Fundamentos do Processamento de Dados

Dois trabalhos práticos das disciplinas **Python para Processamento de Dados** e **SQL e Modelagem Relacional**. Foram feitos originalmente em notebooks no Deepnote e trazidos para cá como scripts que rodam fora dele.

## [`python-processamento-dados`](python-processamento-dados)

Assessment em duas partes:

| Arquivo | O que faz |
|---|---|
| `parte_a_exercicios.py` | Exercícios 1 a 12 em Python puro: fatiamento de strings, filas com listas, operações de conjunto, list comprehension, limpeza de cadastros, leitura e escrita de `.txt` e `.json`, depuração com `try/except/else`, *pivot* de vendas por mês, detecção de incidentes em log e deduplicação de cadastros com `set` |
| `servico_flask.py` | Exercícios 13 e 14: serviço web em **Flask** com a rota `GET /produtos-comuns`. A lógica fica numa função separada da rota |
| `cliente_requests.py` | Exercício 15: consome a rota com `requests` |
| `chamada_ia.py` | Exercício 16: chamada a uma API de IA (OpenRouter). A chave vem da variável de ambiente `OPENROUTER_API_KEY`, nunca do código |

```bash
cd python-sql/python-processamento-dados
python parte_a_exercicios.py           # só biblioteca padrão

pip install -r requirements.txt
python servico_flask.py                # terminal 1: sobe em http://localhost:8080
python cliente_requests.py             # terminal 2
```

## [`sql-modelagem-relacional`](sql-modelagem-relacional)

16 exercícios de **DML e DDL** em dois sistemas fictícios:

- **Farmácia VidaPlus** (`01_` e `02_`): `INSERT`, `DELETE` seguro com `WHERE`, `ALTER TABLE ADD COLUMN`, reajuste em massa com `UPDATE`, status de lotes vencidos com data dinâmica, `DELETE` x `DROP TABLE` e reestruturação de tabela em três passos (nova tabela, migração dos dados, descarte da antiga).
- **StreamCast** (`03_` e `04_`): inserção em lote, correção pontual, publicação automática por data, filtros com `strftime`, classificação com `CASE WHEN`, política de retenção (contagem antes de remover) e rotina de manutenção trimestral.

```bash
cd python-sql/sql-modelagem-relacional
python executar.py     # roda tudo num SQLite em memória e mostra as tabelas finais
```

## Revisão para o portfólio

Depois da avaliação, revisei os trabalhos para publicar aqui:

- **Python:** a indentação do `return` no exercício 12 foi corrigida. O formato do `aprovados.txt` no exercício 6 agora segue o enunciado (`nome,categoria`). A chave de API saiu do código.
- **SQL:** a sintaxe de datas foi adaptada para SQLite (`date('now', '-2 years')`). Também corrigi quatro erros:
  - o título do exercício 10;
  - os status `'publicado'` (exercício 11) e `'arquivado'` (exercício 16);
  - o formato `%Y` no `strftime` do exercício 12.
- **Inserções:** os ids passaram a ser gerados pelo banco.
