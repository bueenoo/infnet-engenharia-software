# Java — TP2: strings, métodos e classes

Evolução do sistema de **pedidos de logística**: o pedido sai do `main` e vira uma classe com regras próprias. Um pacote por exercício, para mostrar a evolução passo a passo.

| Pacote | Classe principal | Conceito |
|---|---|---|
| `exercicio01` | `LeitorPedido` | Leitura e `split` de linhas `codigo;peso;destino` |
| `exercicio02` | `ValidadorCodigo` | Normalização e validação de código (3 letras + 4 dígitos) |
| `exercicio03` | `ResumoDiario` | Saída formatada com `printf` / `String.format` |
| `exercicio04` | `ProgramaValidacao` | Lógica extraída para métodos `public static` reutilizáveis |
| `exercicio05` | `ValidacaoEmLote` | Sobrecarga de métodos (`String` e `String[]`) |
| `exercicio06` | `CadastroPedidos` | Classe `Pedido` com dois construtores e getters |
| `exercicio07` | `RastreioPedidos` | `LocalDateTime` para registrar o instante de criação |
| `exercicio08` | `TestePesoPedido` | Encapsulamento: o setter recusa peso inválido |
| `exercicio09` | `ControleDespacho` | `enum Prioridade` e `record DespachoPedido` imutável |
| `exercicio10` | `PainelPedidos` | Composição (`Pedido` + `Endereco`) e contador `static` |

## Executar

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out br.edu.infnet.uanderson.exercicio10.PainelPedidos
```
