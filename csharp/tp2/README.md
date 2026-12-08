# C# — TP2: strings, métodos e classes

O estacionamento passa a tratar **placas de veículos** e a ter uma classe `Veiculo`. O relatório completo, com as decisões de design, está em [`RELATORIO.md`](RELATORIO.md).

| Projeto | Conceito |
|---|---|
| `NormalizadorPlaca` | Manipulação de strings (`Trim`, `ToUpper`, `Replace`) |
| `ResumoDiario` | Formatação de saída e interpolação de strings |
| `ValidadorPlaca` | Validação de placa no padrão antigo e Mercosul |
| `CadastroVeiculo` | Classe `Veiculo` com propriedades e construtor |
| `ValorPagoVeiculo` | Regra de cobrança como método da classe |
| `SistemaRecibo` | Integração final: `Veiculo` + `ReciboSaida` |

## Executar

```bash
dotnet run --project SistemaRecibo
```
