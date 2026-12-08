"""
Parte B — Exercício 15: consumo do serviço com requests.

Com o servico_flask.py rodando, este script chama GET /produtos-comuns e exibe o resultado.
A URL base pode ser trocada pela variável de ambiente BASE_URL.
"""

import os

import requests

base_url = os.environ.get("BASE_URL", "http://localhost:8080")
url_completa = f"{base_url}/produtos-comuns"

resposta = requests.get(url_completa, timeout=10)

if resposta.status_code == 200:
    produtos = resposta.json()
    print("Produtos disponíveis em ambas as filiais:")
    for produto in produtos:
        print(f"- {produto}")
else:
    print(f"Erro ao acessar o serviço: código {resposta.status_code}")
