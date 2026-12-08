"""
Parte B — Exercício 16: chamada simples a uma API de IA (OpenRouter).

A chave NÃO fica no código: defina a variável de ambiente OPENROUTER_API_KEY antes de rodar.
    PowerShell:  $env:OPENROUTER_API_KEY = "sua-chave"
"""

import os
import sys

import requests

chave_api = os.environ.get("OPENROUTER_API_KEY")
if not chave_api:
    sys.exit("Defina a variável de ambiente OPENROUTER_API_KEY antes de rodar.")

url = "https://openrouter.ai/api/v1/chat/completions"
pergunta = "Explique em uma frase o que é uma API."

headers = {
    "Authorization": f"Bearer {chave_api}",
    "Content-Type": "application/json",
}
corpo = {
    "model": "openrouter/free",
    "messages": [{"role": "user", "content": pergunta}],
}

resposta = requests.post(url, headers=headers, json=corpo, timeout=60)

if resposta.status_code == 200:
    dados = resposta.json()
    resposta_ia = dados["choices"][0]["message"]["content"]
    print(resposta_ia)
else:
    print(f"Erro na chamada: código {resposta.status_code}")
