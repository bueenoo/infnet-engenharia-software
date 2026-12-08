"""
Python para Processamento de Dados — Assessment (Parte A, exercícios 1 a 12)

Python puro: strings, listas, dicionários, sets, arquivos, JSON e tratamento de erros.
Os arquivos de entrada (.txt e .json) são criados numa pasta temporária ao rodar o script.

Como rodar:  python parte_a_exercicios.py
"""

import json
import os
import tempfile

# Os exercícios leem e gravam arquivos; tudo acontece numa pasta temporária
os.chdir(tempfile.mkdtemp(prefix="dr4_"))


def titulo(texto):
    print(f"\n{'=' * 60}\n{texto}\n{'=' * 60}")


# ---------------------------------------------------------------------------
titulo("Exercício 1 — Códigos de rastreio (fatiamento de strings)")
codigos = "BR1023SP BR0987RJ IN4456SP BR2201MG IN0012RJ BR3345SP"
lista_codigos = codigos.split()
total_nacional = 0
total_sp = 0
for codigo in lista_codigos:
    origem = codigo[:2]
    numero = codigo[2:6]
    destino = codigo[6:]
    print(f"{codigo} -> origem: {origem} | numero: {numero} | destino: {destino}")
    if origem == "BR":
        total_nacional += 1
    if destino == "SP":
        total_sp += 1
print(f"Encomendas de origem nacional: {total_nacional}")
print(f"Encomendas com destino SP: {total_sp}")


# ---------------------------------------------------------------------------
titulo("Exercício 2 — Fila de atendimento (listas)")
fila = ["Ana", "Diego", "Marcos", "Bia", "Rafa", "Tom"]
prioridade = "PRIORIDADE-Lucas"
novos_clientes = ["Bruno", "Carla"]
print("Fila inicial:")
for indice, nome in enumerate(fila, start=1):
    print(f"{indice} - {nome}")
fila.pop(0)
fila.pop(0)
fila.insert(0, prioridade)
fila.extend(novos_clientes)
print("\nFila final:")
for indice, nome in enumerate(fila, start=1):
    print(f"{indice} - {nome}")


# ---------------------------------------------------------------------------
titulo("Exercício 3 — Workshops (operações de conjunto)")
workshop_a = ["Ana", "Bruno", "Carla", "Ana", "Davi", "Bruno"]
workshop_b = ["Carla", "Edu", "Davi", "Carla", "Fabi"]
novo_a = ["Nina", "Luís"]
remover_b = ["Edu"]
conjunto_a = set(workshop_a)
conjunto_b = set(workshop_b)
conjunto_a.update(novo_a)
for participante in remover_b:
    conjunto_b.discard(participante)
print(f"Total de participantes distintos: {len(conjunto_a | conjunto_b)}")
print(f"Participaram dos dois: {conjunto_a & conjunto_b}")
print(f"Participaram apenas do A: {conjunto_a - conjunto_b}")
print(f"Tamanho final do conjunto A: {len(conjunto_a)}")


# ---------------------------------------------------------------------------
titulo("Exercício 4 — Vitrine digital (list comprehension)")
produtos = [
    ["Fone", 80.0, 5],
    ["Monitor", 150.0, 0],
    ["Teclado", 120.0, 3],
    ["Mouse", 45.0, 0],
    ["Cadeira", 220.0, 2],
]
nomes_disponiveis = [produto[0] for produto in produtos if produto[2] > 0]
precos_vitrine = [produto[1] * 0.9 if produto[1] > 100 else produto[1]
                  for produto in produtos if produto[2] > 0]
vitrine = dict(zip(nomes_disponiveis, precos_vitrine))
print("Nomes disponíveis:", nomes_disponiveis)
print("Dicionário da vitrine:", vitrine)


# ---------------------------------------------------------------------------
titulo("Exercício 5 — Limpeza de cadastro (strings)")
cadastro = """  Ana Souza ;ana@mail.com ; (11) 99999-8888
Bruno Lima;  bruno@mail.com;(21) 98888-7777
 Carla Reis ; carla@mail.com ; (31) 3333-2211 """


def limpar_linha(linha_bruta):
    partes = linha_bruta.split(';')
    nome = partes[0].strip()
    email = partes[1].strip()
    telefone_bruto = partes[2]
    telefone = "".join([char for char in telefone_bruto if char.isdigit()])
    return (nome, email, telefone)


for linha in cadastro.strip().split('\n'):
    nome_limpo, email_limpo, telefone_limpo = limpar_linha(linha)
    print(f"{nome_limpo} | {email_limpo} | {telefone_limpo}")


# ---------------------------------------------------------------------------
titulo("Exercício 6 — Inscrições da maratona (arquivos + try/except)")
conteudo = """Ana,22,backend
Bruno,17,frontend
Carla,30,backend
Davi,dezesseis,mobile
Edu,25
Fabi,19,backend"""
with open("inscricoes.txt", "w", encoding="utf-8") as f:
    f.write(conteudo)


def processar_inscricoes(arquivo_entrada, arquivo_saida):
    total_lidas = 0
    total_aprovados = 0
    total_invalidas = 0
    with open(arquivo_entrada, 'r', encoding='utf-8') as f_in, \
         open(arquivo_saida, 'w', encoding='utf-8') as f_out:
        for linha in f_in:
            linha = linha.strip()
            if not linha:
                continue
            total_lidas += 1
            partes = linha.split(',')
            try:
                nome = partes[0].strip()
                idade = int(partes[1].strip())
                categoria = partes[2].strip()
            except (ValueError, IndexError):
                total_invalidas += 1
                continue
            if idade >= 18:
                f_out.write(f"{nome},{categoria}\n")
                total_aprovados += 1
    print(f"Total de linhas lidas: {total_lidas}")
    print(f"Total de aprovados: {total_aprovados}")
    print(f"Total de linhas inválidas: {total_invalidas}")


processar_inscricoes("inscricoes.txt", "aprovados.txt")
with open("aprovados.txt", encoding="utf-8") as f:
    print("aprovados.txt:\n" + f.read().strip())


# ---------------------------------------------------------------------------
titulo("Exercício 7 — Relatório de médias da turma")
turma = [
    ["Ana", 7.0, 8.5, 6.0],
    ["Bruno", 9.0, 9.5, 8.0],
    ["Carla", 5.0, 6.0, 7.5],
    ["Davi", 8.0, 7.0, 9.0],
]


def calcular_media(notas):
    return sum(notas) / len(notas)


medias_alunos = {}
soma_turma = 0
print("--- Relatório de Médias ---")
for dados in turma:
    nome = dados[0]
    notas = dados[1:]
    media = calcular_media(notas)
    medias_alunos[nome] = media
    soma_turma += media
    print(f"Aluno(a) {nome}: {media:.1f}")
media_geral = soma_turma / len(turma)
melhor_aluno = max(medias_alunos, key=medias_alunos.get)
maior_media = medias_alunos[melhor_aluno]
print("-" * 27)
print(f"Média geral da turma: {media_geral:.1f}")
print(f"Maior média: {melhor_aluno} ({maior_media:.1f})")
# JUSTIFICATIVA:
# Faz mais sentido usar um dicionário. Como o objetivo é ligar o nome do aluno à sua média,
# o dicionário é perfeito porque trabalha com o esquema "chave" (nome) e "valor" (média).
# Com uma lista daria muito mais trabalho procurar de quem é cada nota depois, porque
# seria preciso controlar a posição de cada item; com o dicionário fica organizado e direto.


# ---------------------------------------------------------------------------
titulo("Exercício 8 — Pedidos do e-commerce (JSON)")
pedidos = [
    {"cliente": "Ana", "itens": [{"produto": "Fone", "qtd": 2, "preco": 80.0},
                                  {"produto": "Mouse", "qtd": 1, "preco": 45.0}]},
    {"cliente": "Bruno", "itens": [{"produto": "Monitor", "qtd": 1, "preco": 150.0}]},
    {"cliente": "Ana", "itens": [{"produto": "Cadeira", "qtd": 1, "preco": 220.0}]},
    {"cliente": "Carla", "itens": [{"produto": "Teclado", "qtd": 3, "preco": 120.0}]},
]
with open("pedidos.json", "w", encoding="utf-8") as f:
    json.dump(pedidos, f)


def calcular_total_pedido(pedido):
    total = 0
    for item in pedido["itens"]:
        total += item["qtd"] * item["preco"]
    return total


with open("pedidos.json", "r", encoding="utf-8") as f:
    lista_pedidos = json.load(f)
pedidos_acima_de_100 = []
gasto_por_cliente = {}
for pedido in lista_pedidos:
    cliente = pedido["cliente"]
    total_pedido = calcular_total_pedido(pedido)
    if total_pedido > 100:
        pedidos_acima_de_100.append({"cliente": cliente, "total": total_pedido})
        if cliente in gasto_por_cliente:
            gasto_por_cliente[cliente] += total_pedido
        else:
            gasto_por_cliente[cliente] = total_pedido
print("--- Pedidos acima de R$ 100,00 ---")
for p in pedidos_acima_de_100:
    print(f"Cliente: {p['cliente']} | Total: R$ {p['total']:.2f}")
print("\n--- Total acumulado por cliente ---")
for cliente, total in gasto_por_cliente.items():
    print(f"{cliente}: R$ {total:.2f}")


# ---------------------------------------------------------------------------
titulo("Exercício 9 — Depuração com try/except/else")
alunos = {"Ana": [8, 9, 7], "Bruno": [], "Carla": [6, "x", 8]}
fila = ["10", "20", "abc", "30"]
for nome in alunos:
    notas = alunos[nome]
    try:  # a conta pode quebrar o programa
        media = sum(notas) / len(notas)
    except (ZeroDivisionError, TypeError):
        # Defeitos: Bruno tem lista vazia (divisão por zero) e Carla tem letra (erro no sum).
        pass  # ignora o aluno com dados inválidos e segue para o próximo
    else:
        # o print fica no else: só imprime se a conta deu certo
        print(nome, media)

i = 0
total = 0
while i <= len(fila):
    try:  # tenta converter o texto em número
        valor = int(fila[i])
    except (ValueError, IndexError):
        # Defeitos: "abc" não vira número (ValueError) e o laço lê a posição 4,
        # que não existe (IndexError, por causa do <=).
        pass
    else:
        total = total + valor
    # o incremento fica fora do try/else para o laço sempre andar e não ficar infinito
    i = i + 1
print("Total da fila:", total)


# ---------------------------------------------------------------------------
titulo("Exercício 10 — Pivot de vendas por mês")
vendas = [
    {"cliente": "Ana",   "produto": "Fone",    "qtd": 2, "mes": "2026-04"},
    {"cliente": "Bruno", "produto": "Monitor", "qtd": 1, "mes": "2026-04"},
    {"cliente": "Ana",   "produto": "Fone",    "qtd": 1, "mes": "2026-05"},
    {"cliente": "Carla", "produto": "Teclado", "qtd": 3, "mes": "2026-04"},
    {"cliente": "Ana",   "produto": "Mouse",   "qtd": 2, "mes": "2026-05"},
    {"cliente": "Bruno", "produto": "Fone",    "qtd": 1, "mes": "2026-05"},
    {"cliente": "Carla", "produto": "Fone",    "qtd": 2, "mes": "2026-05"},
]
with open("vendas.json", "w", encoding="utf-8") as f:
    json.dump(vendas, f)


def pivotar_vendas(lista_vendas):
    vendas_pivotadas = {}
    for venda in lista_vendas:
        mes = venda["mes"]
        produto = venda["produto"]
        qtd = venda["qtd"]
        if mes not in vendas_pivotadas:
            vendas_pivotadas[mes] = {}
        if produto not in vendas_pivotadas[mes]:
            vendas_pivotadas[mes][produto] = 0
        vendas_pivotadas[mes][produto] += qtd
    return vendas_pivotadas


try:
    with open("vendas.json", "r", encoding="utf-8") as f:
        dados_vendas = json.load(f)
except FileNotFoundError:
    print("Erro: o arquivo 'vendas.json' não foi encontrado.")
except Exception as e:
    print(f"Erro inesperado ao ler o arquivo: {e}")
else:
    vendas_por_mes = pivotar_vendas(dados_vendas)
    for mes in sorted(vendas_por_mes.keys()):
        produtos_do_mes = vendas_por_mes[mes]
        produto_mais_vendido = max(produtos_do_mes, key=produtos_do_mes.get)
        qtd_mais_vendido = produtos_do_mes[produto_mais_vendido]
        print(f"{mes} -> {produtos_do_mes} | mais vendido: {produto_mais_vendido} ({qtd_mais_vendido})")


# ---------------------------------------------------------------------------
titulo("Exercício 11 — Detecção de incidentes em log")
log = """2026-05-20 09:01 | INFO  | ana    | login
2026-05-20 09:05 | ERROR | bruno  | falha de pagamento
2026-05-20 09:12 | WARN  | ana    | sessao expirando
2026-05-20 09:15 | ERROR | carla  | timeout na consulta
2026-05-20 09:20 | ERROR | bruno  | falha de pagamento
2026-05-20 09:33 | INFO  | bruno  | retry
2026-05-20 09:40 | ERROR | ana    | senha invalida
2026-05-20 09:55 | ERROR | carla  | timeout na consulta
2026-05-20 10:02 | WARN  | carla  | rate limit
2026-05-20 10:15 | ERROR | bruno  | falha de pagamento"""
with open("log.txt", "w", encoding="utf-8") as f:
    f.write(log)


def detectar_incidentes(nome_arquivo):
    incidentes = []
    ultimo_status = {}
    try:
        with open(nome_arquivo, "r", encoding="utf-8") as f:
            for linha in f:
                linha = linha.strip()
                if not linha:
                    continue
                partes = linha.split("|")
                timestamp = partes[0].strip()
                nivel = partes[1].strip()
                usuario = partes[2].strip()
                acao = partes[3].strip()
                if nivel == "ERROR" and ultimo_status.get(usuario) == "ERROR":
                    incidentes.append({"usuario": usuario, "timestamp": timestamp, "acao": acao})
                ultimo_status[usuario] = nivel
    except FileNotFoundError:
        print(f"Erro: arquivo '{nome_arquivo}' não encontrado.")
    return incidentes


lista_incidentes = detectar_incidentes("log.txt")
print("Incidentes detectados:")
for incidente in lista_incidentes:
    print(f"- {incidente['usuario']} em {incidente['timestamp']} ({incidente['acao']})")
print(f"Total: {len(lista_incidentes)}")


# ---------------------------------------------------------------------------
titulo("Exercício 12 — Deduplicação de cadastros (sets)")
cadastros = [
    {"nome": "Ana Silva",   "email": "ana@mail.com",     "telefone": "11999998888"},
    {"nome": "Bruno Lima",  "email": "bruno@mail.com",   "telefone": "(21) 98888-7777"},
    {"nome": "ANA",         "email": "ANA@MAIL.COM ",    "telefone": "11000001111"},
    {"nome": "Carla Reis",  "email": "carla@mail.com",   "telefone": "3133332211"},
    {"nome": "Bruno B.",    "email": "outro@mail.com",   "telefone": "21988887777"},
]


def limpar_cadastros(lista_cadastros):
    cadastros_unicos = []
    descartados = []
    emails_vistos = set()
    telefones_vistos = set()
    for cadastro in lista_cadastros:
        email_limpo = cadastro["email"].strip().lower()
        telefone_limpo = "".join([char for char in cadastro["telefone"] if char.isdigit()])
        if email_limpo in emails_vistos:
            descartados.append({"nome": cadastro["nome"], "motivo": "email"})
        elif telefone_limpo in telefones_vistos:
            descartados.append({"nome": cadastro["nome"], "motivo": "telefone"})
        else:
            cadastros_unicos.append(cadastro)
            emails_vistos.add(email_limpo)
            telefones_vistos.add(telefone_limpo)
    return cadastros_unicos, descartados


unicos, duplicatas = limpar_cadastros(cadastros)
print(f"Cadastros únicos preservados: {len(unicos)}")
print(f"Cadastros descartados: {len(duplicatas)}")
print("Lista de descartados:")
for d in duplicatas:
    print(f"- {d['nome']} (motivo: {d['motivo']})")
