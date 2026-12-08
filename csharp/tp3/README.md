# C# — TP3: orientação a objetos

Um único projeto, `EstacionamentoPOO`, porque os exercícios são cumulativos: o `Veiculo` vira abstrato, ganha interface e depois evento. O `Program.cs` tem um método por exercício (1 a 11), executados em ordem. Explicação de cada um em [`RELATORIO.md`](RELATORIO.md).

```
EstacionamentoPOO/
├── Entidades/   Veiculo (abstract), VeiculoAvulso, VeiculoMensalista, Reserva, PosicaoVaga (struct)
├── Interfaces/  IMonitoravel
├── Excecoes/    VagaIndisponivelException
└── Servicos/    Portaria (ouvinte de evento), ControleVagas, FiltroVeiculos, ConversorPlanilha, MapaOcupacao
```

**Conceitos:** herança, `abstract`, polimorfismo, interfaces, `event`, `Func`/`Action`, lambdas com `Sort` e `Find`, exceção personalizada, `TryParse` no padrão *Try*, matriz `bool[,]`, tipos de valor e de referência.

Compila com **0 erros e 0 avisos** (`Nullable` ativado).

## Executar

```bash
dotnet run --project EstacionamentoPOO
```
