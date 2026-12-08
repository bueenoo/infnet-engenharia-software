# TP2: Fundamentos de Desenvolvimento com C# — textos do relatório



---

## Exercício 1 — Arquivo NormalizadorPlaca

Criei o método `NormalizarPlaca`, que recebe a placa digitada e devolve `placa.Trim().ToUpper()`.
O `Trim()` tira os espaços do começo e do fim, e o `ToUpper()` deixa todas as letras maiúsculas.
Para cada placa, a mensagem de confirmação é montada com interpolação: `$"Placa normalizada: {placa}"`.

Entradas testadas:
- `"ABC1D23"` (já normalizada) -> ABC1D23
- `"   RIO2A18   "` (espaços extras) -> RIO2A18
- `"bra3e19"` (minúsculas) -> BRA3E19
- `"  sPa4f56 "` (mistura dos dois) -> SPA4F56

---

## Exercício 2 — Arquivo ResumoDiario

O método `ImprimirResumo(data, totalTickets, mediaHoras)` imprime a linha de resumo com interpolação e especificadores de formato:
- `{mediaHoras:F2}`: sempre duas casas decimais (2,45678 vira 2,46; 3 vira 3,00; 1,5 vira 1,50);
- `{totalTickets:D3}`: total sempre com 3 dígitos (45 vira 045), o que deixa as linhas alinhadas para colar no relatório.

Testei com três conjuntos de dados e a formatação ficou igual nos três.
OBS: a vírgula como separador decimal aparece porque o Windows está em português (pt-BR). O `F2` respeita a cultura do sistema.

---

## Exercício 3 — Arquivo ValidadorPlaca

Separei a lógica em dois métodos:
- `NormalizarPlaca(string)`: devolve a placa sem espaços nas pontas e em maiúsculas;
- `PlacaValida(string)`: devolve `bool`. Primeiro confere se a placa tem exatamente 7 caracteres. Depois, sem usar Regex, confere posição por posição com `char.IsLetter` e `char.IsDigit`, seguindo o padrão Mercosul (posições 0–2 letras, 3 dígito, 4 letra, 5–6 dígitos).

O programa principal só chama os dois métodos para cada placa. Testei placas válidas e inválidas: placa no padrão antigo `ABC1234`, dígito no lugar errado, tamanho errado e espaço no meio (o `Trim()` só remove espaços das pontas, então essa placa é rejeitada).

---

## Exercício 4 — Arquivo CadastroVeiculo (Veiculo.cs + Program.cs)

A classe `Veiculo` fica no arquivo `Veiculo.cs`, dentro do namespace `CadastroVeiculo.Entidades`. O `Program.cs` usa `using CadastroVeiculo.Entidades;` para acessá-la.

- Campos privados: `_placa`, `_horarioEntrada` e `_tipo`, que só podem ser lidos de fora por propriedades somente leitura (`Placa`, `HorarioEntrada`, `Tipo`).
- Construtor 1: recebe placa, horário de entrada e tipo.
- Construtor 2: recebe só placa e tipo. Ele chama o construtor 1 com `: this(placa, DateTime.Now, tipo)`, assim a lógica de atribuição não é duplicada.

No `Main` criei 4 veículos: 2 com cada construtor. Os criados com o construtor 2 aparecem com o horário real da execução.

---

## Exercício 5 — Arquivo ValorPagoVeiculo

Adicionei o campo privado `_valorPago` (tipo `decimal`, que é o tipo indicado para dinheiro porque não tem os erros de arredondamento do `double`) e a propriedade:

```csharp
public decimal ValorPago
{
    get { return _valorPago; }
    set
    {
        if (value >= 0)
        {
            _valorPago = value;
        }
    }
}
```

O `get` é público. O `set` só aceita valores maiores ou iguais a zero. Se o valor for negativo, a atribuição é ignorada e o valor anterior fica guardado, sem lançar exceção.
No teste, o veículo recebe R$ 25,00, depois tentamos atribuir R$ -10,00, e o programa confirma que o valor continua R$ 25,00. Também testei o zero (cortesia), que é aceito.

---

## Exercício 6 — Arquivo SistemaRecibo (Veiculo.cs + ReciboSaida.cs + Program.cs)

Defini o record no arquivo `ReciboSaida.cs`:

```csharp
public record ReciboSaida(string Placa, decimal ValorFinalPago);
```

No `Main`, criei o recibo a partir de um `Veiculo` que já tinha `ValorPago` definido: `new ReciboSaida(veiculo.Placa, veiculo.ValorPago)`. Depois imprimi o conteúdo do recibo.

**Por que record e não class mutável?**
O recibo é um documento de algo que já aconteceu, então ele não deve mudar depois de emitido. O record posicional cria propriedades somente leitura (`init`): se alguém tentar `recibo.ValorFinalPago = 0`, o código nem compila (erro CS8852). Para corrigir um recibo é preciso gerar outro com `with`, e o original continua intacto. Além disso, o record já vem com `ToString()` legível e comparação por valor: dois recibos com a mesma placa e o mesmo valor são considerados iguais. Isso é útil para conferir o faturamento.

**Quais campos de Veiculo ficam públicos e quais ficam privados?**
- **Todos os campos ficam privados** (`_placa`, `_horarioEntrada`, `_tipo`, `_valorPago`). Nenhum código fora da classe acessa um campo diretamente. O acesso é sempre por propriedades.
- **Placa, HorarioEntrada e Tipo**: propriedades públicas só com `get`. Esses dados são definidos na entrada do veículo pelo construtor e não devem mudar enquanto ele está no estacionamento. Se a placa ou o horário de entrada mudassem, o cálculo da tarifa ficaria errado.
- **ValorPago**: propriedade com `get` público e `set` público com validação. O valor só é conhecido na saída, então precisa poder ser atribuído depois da criação, mas a regra dentro do `set` impede valores negativos, que foi o problema do incidente.

---

## Decisões de design (relatório técnico)

1. **Um projeto por exercício**, como no TP1, e **cada classe/record no seu próprio arquivo** (`Veiculo.cs`, `ReciboSaida.cs`), com namespace próprio (`<Projeto>.Entidades`).
2. **Métodos pequenos com uma responsabilidade cada** (`NormalizarPlaca`, `PlacaValida`, `ImprimirResumo`), para reaproveitar a lógica e deixar o `Main` limpo.
3. **Encapsulamento**: todos os campos são privados com prefixo `_`. A leitura é feita por propriedades e a escrita só acontece onde faz sentido, sempre com validação no caso do `ValorPago`.
4. **Construtores encadeados** com `: this(...)`, para não repetir código de inicialização.
5. **`decimal` para valores em dinheiro** e **`record` para dados imutáveis** (recibo).
6. Todos os projetos compilam com **0 erros e 0 avisos** (`dotnet build`), com `Nullable` ativado.
