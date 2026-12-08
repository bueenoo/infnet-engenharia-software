# Java — TP1: fundamentos da linguagem

Programas de console para uma **empresa de logística**: entrada de dados, decisões e laços.

| Classe | O que faz |
|---|---|
| `ConversorUnidades` | Converte unidades de peso e medida usadas nos pedidos |
| `ClassificadorPedido` | Classifica a encomenda (Urgente / Padrão / Leve) pelo peso, com os limites justificados no código |
| `Exercicio7` | Lê pesos até um valor sentinela e conta quantos pedidos caem em cada categoria |
| `MenuLogistica` | Menu interativo com `switch` e repetição |
| `MenuLogisticaExercicio9` | Versão final: integra os exercícios anteriores em um único menu |
| `AnotacoesTP1` | Respostas teóricas (diferença entre `javac` e `java`, JVM, bytecode) |

**Conceitos:** tipos primitivos, operadores, `Scanner`, `if/else`, `switch`, `while`/`do-while`, valor sentinela, contadores.

## Executar

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out br.edu.infnet.uanderson.MenuLogisticaExercicio9
```
