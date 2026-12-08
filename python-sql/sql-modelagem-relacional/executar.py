"""
Roda os scripts SQL num banco SQLite em memória e mostra o estado final das tabelas.
Só usa a biblioteca padrão do Python.

Como rodar:  python executar.py
"""

import sqlite3
from pathlib import Path

PASTA = Path(__file__).parent


def executar(conexao, arquivo):
    print(f"\n>>> {arquivo}")
    conexao.executescript((PASTA / arquivo).read_text(encoding="utf-8"))


def mostrar(conexao, consulta):
    cursor = conexao.execute(consulta)
    colunas = [c[0] for c in cursor.description]
    print(f"\n{consulta}\n" + " | ".join(colunas))
    for linha in cursor.fetchall():
        print(" | ".join(str(v) for v in linha))


with sqlite3.connect(":memory:") as con:
    executar(con, "01_farmacia_setup.sql")
    executar(con, "02_farmacia_exercicios.sql")
    mostrar(con, "SELECT * FROM medicamentos_v2")
    mostrar(con, "SELECT * FROM fornecedores")
    mostrar(con, "SELECT id, status, data_validade FROM lotes_estoque")

    executar(con, "03_streamcast_setup.sql")
    # contagem do Exercício 14 antes da remoção
    mostrar(con, "SELECT COUNT(*) AS total_a_remover FROM inscricoes "
                 "WHERE status = 'cancelada' AND data_cancelamento < date('now', '-2 years')")
    executar(con, "04_streamcast_exercicios.sql")
    mostrar(con, "SELECT * FROM podcasts")
    mostrar(con, "SELECT id, podcast_id, titulo, data_lancamento, status FROM episodios")
    mostrar(con, "SELECT * FROM inscricoes")
    mostrar(con, "SELECT name FROM sqlite_master WHERE type = 'table' ORDER BY name")
