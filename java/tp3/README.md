# Java — TP3: orientação a objetos

O sistema de pedidos ganha uma **hierarquia de classes**: pedidos padrão e expresso, devoluções rastreáveis, validação com exceções próprias e gravação em arquivo.

| Pacote | Classe principal | Conceito |
|---|---|---|
| `comum` | `Endereco` | Classe imutável compartilhada pelos exercícios |
| `exercicio01` | `Exercicio01` | Herança e `super` (`PedidoExpresso extends Pedido`) |
| `exercicio02` | `Exercicio02` | `Pedido` vira classe **abstrata** com duas subclasses |
| `exercicio03` | `Exercicio03` | Método abstrato `calcularCustoTotal()` como contrato |
| `exercicio04` | `Exercicio04` | Polimorfismo com `List<Pedido>` |
| `exercicio05` | `Exercicio05` | Interface `Rastreavel` implementada por pedidos e devoluções |
| `exercicio06` | `Exercicio06` | Histórico de eventos com coleções e `LocalDateTime` |
| `exercicio07` | `Exercicio07` | Exceção própria `DestinoInvalidoException` e Streams |
| `exercicio08` | `Exercicio08` | Escrita em arquivo com `BufferedWriter` e `try-with-resources` |
| `exercicio09` | `PainelSemanal` | Arrays e matrizes, validação de consistência |

## Executar

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out br.edu.infnet.uanderson.exercicio04.Exercicio04
```
