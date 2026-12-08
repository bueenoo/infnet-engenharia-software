"""
Parte B — Exercícios 13 e 14: serviço web em Flask.

GET /produtos-comuns devolve, em JSON, os produtos presentes nas duas filiais.
A lógica fica numa função auxiliar; a rota só chama a função e serializa o resultado.

Como rodar:
    pip install -r requirements.txt
    python servico_flask.py          # sobe em http://localhost:8080
"""

import json

import flask

app = flask.Flask(__name__)

LOJA_A = ["Fone", "Monitor", "Teclado", "Mouse", "Cadeira"]
LOJA_B = ["Teclado", "Mouse", "Webcam", "Mesa", "Fone"]


def itens_comuns(lista1, lista2):
    """Devolve os elementos que aparecem nas duas listas."""
    comuns = set(lista1).intersection(lista2)
    return list(comuns)


@app.route("/produtos-comuns")
def rota_produtos_comuns():
    produtos = itens_comuns(LOJA_A, LOJA_B)
    return json.dumps(produtos, ensure_ascii=False)


if __name__ == "__main__":
    app.run(host="0.0.0.0", port=8080)
