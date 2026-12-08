# Engenharia de Software — Instituto Infnet

Trabalhos práticos que fiz na graduação em **Engenharia de Software** no Instituto Infnet. O repositório mostra a minha evolução: comecei com programas de console simples e cheguei a orientação a objetos, exceções, coleções, arquivos e lambdas, em **Java** e em **C#**.

Todos os projetos compilam e rodam. Cada pasta tem um README explicando o que o programa faz e como executar.

**Autor:** Uanderson Bueno · [LinkedIn](https://www.linkedin.com/in/uandersonbueno/) · [GitHub](https://github.com/bueenoo)

## Conteúdo

| Pasta | Disciplina | Domínio | Conceitos principais |
|---|---|---|---|
| [`java/tp1`](java/tp1) | Fundamentos de Desenvolvimento com Java | Logística | Tipos, operadores, `if`/`switch`, laços, menus |
| [`java/tp2`](java/tp2) | Fundamentos de Desenvolvimento com Java | Logística | Strings, métodos estáticos, sobrecarga, classes, encapsulamento, `enum`, `record`, composição |
| [`java/tp3`](java/tp3) | Fundamentos de Desenvolvimento com Java | Logística | Herança, classes abstratas, polimorfismo, interfaces, exceções, arquivos, arrays e matrizes |
| [`csharp/tp1`](csharp/tp1) | Fundamentos de Desenvolvimento com C# | Estacionamento | Tipos, operadores, controle de fluxo, `TryParse`, menu com `do-while` |
| [`csharp/tp2`](csharp/tp2) | Fundamentos de Desenvolvimento com C# | Estacionamento | Strings, métodos, classes, propriedades, encapsulamento |
| [`csharp/tp3`](csharp/tp3) | Fundamentos de Desenvolvimento com C# | Estacionamento | Herança, classe abstrata, interfaces, eventos, `Func`/`Action`, lambdas, exceções, `struct`, matrizes |
| [`projeto-de-bloco-backend`](projeto-de-bloco-backend) | Projeto de Bloco: Desenvolvimento Back-End | Biblioteca universitária | Requisitos, casos de uso, UML, programa standalone em .NET |

## Tecnologias

- **Java 21** (JDK; testado com Microsoft Build of OpenJDK 21)
- **C# / .NET 10** (SDK 10)
- **UML / PlantUML** para documentação de requisitos

## Como rodar

**Java**: na pasta do TP, compile e execute a classe desejada:

```bash
cd java/tp2
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out br.edu.infnet.uanderson.exercicio10.PainelPedidos
```

No IntelliJ: abra a pasta do TP, marque `src` como *Sources Root* e rode o `main` desejado.

**C#**: em cada projeto:

```bash
dotnet run --project csharp/tp3/EstacionamentoPOO
```

Ou abra o arquivo `.slnx` no Visual Studio e pressione F5.

## Próximos passos

O Projeto de Bloco continua: o programa standalone vai virar um serviço com API, persistência e documentação (abordagem *Spec-First*). Esta pasta será atualizada a cada entrega.
