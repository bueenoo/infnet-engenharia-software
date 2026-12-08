# TP3: Fundamentos de Desenvolvimento com C# — relatório técnico

**Aluno:** Uanderson Bueno

---

## Organização do projeto

Diferente do TP1 e do TP2 (um projeto por exercício), no TP3 os exercícios são cumulativos: o `Veiculo` do Exercício 1 vira abstrato no Exercício 2, ganha interface no 4 e evento no 6. Por isso usei **um único projeto** (`EstacionamentoPOO`), com **cada classe/interface no seu próprio arquivo** e um método por exercício no `Program.cs` (`Exercicio01_...` até `Exercicio11_...`), executados em ordem pelo `Main`.

```
EstacionamentoPOO/
├── Program.cs                         (um método por exercício)
├── Entidades/
│   ├── Veiculo.cs                     (abstract, IMonitoravel, evento SaidaRegistrada)
│   ├── VeiculoAvulso.cs               (cobra por hora)
│   ├── VeiculoMensalista.cs           (valor fixo mensal)
│   ├── Reserva.cs                     (IMonitoravel, não é Veiculo)
│   └── PosicaoVaga.cs                 (struct)
├── Interfaces/IMonitoravel.cs
├── Excecoes/VagaIndisponivelException.cs
└── Servicos/
    ├── Portaria.cs                    (ouvinte do evento)
    ├── ControleVagas.cs               (RegistrarEntrada + exceção)
    ├── FiltroVeiculos.cs              (filtro com Func<Veiculo, bool>)
    ├── ConversorPlanilha.cs           (TentarConverterMinutos)
    └── MapaOcupacao.cs                (matriz bool[,])
```

Os exemplos usam uma data fixa (03/12/2026) para que a saída seja sempre a mesma. O projeto compila com **0 erros e 0 avisos** (`dotnet build`, `Nullable` ativado).

---

## Exercício 1 — VeiculoAvulso

`VeiculoAvulso : Veiculo` adiciona o campo `_valorHora`. O construtor chama `: base(placa, horarioEntrada, tipo)`, então os campos herdados são preenchidos antes de o corpo do construtor definir o valor por hora.

`CalcularValorPago()` usa a mesma regra do TP1: horas cheias com `/` e, se sobrar algum minuto (`%`), soma mais uma hora. No `Main`, dois avulsos: carro com 135 min a R$ 10/h → 3h → **R$ 30,00**; moto com 50 min a R$ 5/h → 1h → **R$ 5,00**.

## Exercício 2 — Veiculo abstrato e VeiculoMensalista

`Veiculo` virou `public abstract class`, com construtor `protected`. A linha `new Veiculo(...)` passa a dar erro de compilação (CS0144), e deixei ela comentada no `Program.cs` como prova. `CalcularValorPago()` foi declarado como `abstract` em `Veiculo` e recebe `override` nas duas subclasses:

- **Avulso:** horas iniciadas × valor por hora;
- **Mensalista:** devolve sempre a mensalidade, independente do tempo (testei 20 min e 660 min, ambos R$ 250,00).

## Exercício 3 — Receita com polimorfismo

A `List<Veiculo>` tem 3 avulsos e 2 mensalistas. O `foreach` chama `veiculo.CalcularValorPago()` pela referência do tipo `Veiculo`, sem cast, e soma tudo: **receita total R$ 465,00**.

**Como o dynamic dispatch escolhe a versão certa:**
Como `CalcularValorPago` é `abstract` (portanto virtual), o compilador não decide qual código executar. Ele gera uma chamada virtual (`callvirt`). Em tempo de execução, o CLR olha o **tipo real do objeto** no heap (`VeiculoAvulso` ou `VeiculoMensalista`), e não o tipo da variável (`Veiculo`). Pela tabela de métodos virtuais desse tipo ele encontra o `override` correspondente. Por isso o mesmo laço calcula cada item com a fórmula certa, e um novo perfil de cobrança no futuro funcionaria nele sem mudar uma linha.

## Exercício 4 — Interface IMonitoravel

`IMonitoravel` define só `string ObterStatus()`. `Veiculo` implementa a interface com um método `virtual` (status "no pátio desde..." ou "saiu às... e pagou...") e o `VeiculoMensalista` acrescenta o valor do plano com `override`. A classe `Reserva` **não herda de Veiculo** (o carro ainda não chegou), mas implementa a mesma interface e mostra placa prevista, vaga (`PosicaoVaga`) e horário previsto.

O método `ExibirStatusSeMonitoravel(object objeto)` testa com `objeto is IMonitoravel` e converte com `objeto as IMonitoravel` antes de chamar `ObterStatus()`. Testei com um veículo que já saiu, um ainda no pátio, uma reserva, uma `string` e um `int`. Os dois últimos mostram "não implementa IMonitoravel".

## Exercício 5 — Sort e Find com lambda

```csharp
saidasDoDia.Sort((a, b) => b.CalcularValorPago().CompareTo(a.CalcularValorPago()));
Veiculo? encontrado = saidasDoDia.Find(v => v.CalcularValorPago() > 50.00);
```

Inverter `b` com `a` no `CompareTo` deixa a ordem decrescente. Também ordenei por tempo de permanência trocando só a lambda. O `Find` devolve `null` se ninguém atender ao critério, então o resultado é testado antes de usar.

**O que a lambda representa aqui:**
`(a, b) => ...` é um bloco de código anônimo passado como argumento. O compilador o converte em um delegate `Comparison<Veiculo>` (ou `Predicate<Veiculo>` no `Find`), e o `Sort` chama esse delegate toda vez que precisa comparar dois itens. Sem a lambda eu teria que criar um método nomeado (`CompararPorValorDecrescente`) para cada critério de ordenação, usado uma vez só e longe de onde é usado. Com a lambda, a regra fica escrita no próprio ponto da chamada, e mudar o critério é trocar uma linha.

## Exercício 6 — Evento SaidaRegistrada

Em `Veiculo`: `public event Action<Veiculo>? SaidaRegistrada;`. O método `RegistrarSaida(DateTime)` guarda o horário, calcula o valor final e só então dispara `SaidaRegistrada?.Invoke(this)`. A classe `Portaria` tem `Monitorar(params Veiculo[])`, que faz `veiculo.SaidaRegistrada += AoRegistrarSaida`. No `Main` a portaria monitora três veículos, e cada `RegistrarSaida` imprime o log com placa e valor. `Veiculo` não conhece a `Portaria`: quem se inscreve é ela.

## Exercício 7 — Func e Action

- `Func<Veiculo, bool> avulsoAcimaDoLimite = v => v is VeiculoAvulso && v.CalcularValorPago() > 20.00;`
- `FiltroVeiculos.Filtrar(List<Veiculo>, Func<Veiculo, bool>)` percorre a lista e devolve só quem passa no critério. Usei o mesmo método com um segundo critério (permanência acima de 5h).
- `Action<string> Log = msg => Console.WriteLine($"[LOG] {msg}");` foi usada em três pontos: as duas filtragens, o disparo do evento `SaidaRegistrada` (inscrita como ouvinte junto da Portaria) e o fim do relatório.

**Comparação dos três mecanismos para passar comportamento:**
Os três permitem trocar comportamento sem mudar quem chama, mas cada um serve para um caso. **Herança com `override`** é a escolha quando existe uma relação "é um" e o comportamento faz parte da identidade do tipo: `VeiculoAvulso` *é* um `Veiculo`, e a fórmula de `CalcularValorPago` é dele, por isso a receita do Exercício 3 soma tudo sem saber o subtipo. **Interface (`IMonitoravel`)** é a escolha quando tipos sem parentesco precisam cumprir o mesmo contrato: `Reserva` não é veículo e não deve herdar campos de placa de entrada ou valor pago, mas o painel precisa do status dela do mesmo jeito que do `Veiculo`. Além disso, uma classe pode implementar várias interfaces, mas só herdar de uma classe. **Delegate/evento** é a escolha quando o comportamento é definido por quem usa e pode mudar em tempo de execução, ou quando um objeto precisa avisar outros sem conhecê-los: o critério do filtro (`Func<Veiculo, bool>`) muda a cada relatório, e o `SaidaRegistrada` deixa a portaria, o log e um futuro painel de faturamento se inscreverem sem que `Veiculo` tenha referência a nenhum deles. Resumindo: herança para *o que o objeto é*, interface para *o que o objeto garante fazer*, e delegate/evento para *o que fazer em um momento*, decidido por quem chama ou por quem escuta.

## Exercício 8 — VagaIndisponivelException

`VagaIndisponivelException : Exception` tem os três construtores padrão e um construtor que recebe número da vaga e placa do ocupante, guardados em propriedades. `ControleVagas` mantém um `Dictionary<int, Veiculo>` de vagas ocupadas. `RegistrarEntrada(veiculo, numeroVaga)` lança a exceção se a vaga já estiver no dicionário, em vez de sobrescrever o registro.

No `Main`, o `try` registra dois veículos na vaga 12. O `catch (VagaIndisponivelException ex)` mostra uma mensagem amigável na segunda tentativa, e o `finally` imprime "Tentativa de registro concluída" com o total de vagas ocupadas (roda com ou sem erro).

## Exercício 9 — TentarConverterMinutos

```csharp
public static bool TentarConverterMinutos(string? texto, out int minutos)
```

Retorna `false` para nulo/vazio, para texto não numérico e para valores negativos. Se a conversão der certo, retorna `true` e entrega o número pelo `out`. Testei `"135"`, `"abc"`, `""`, `"  90 "`, `"12,5"`, `"-20"` e `null`.

**Por que TryXxx e não exceção:**
Na planilha, um valor digitado errado é uma situação **esperada**, não excepcional, e o fluxo normal é só marcar a linha para revisão e seguir. Lançar e capturar exceção é caro (o runtime monta o stack trace e desvia o fluxo), e usar `try/catch` como `if` deixa o código confuso e esconde erros que realmente seriam inesperados. O padrão TryXxx deixa a falha explícita no retorno `bool`, sem custo extra, e o chamador decide o que fazer com um simples `if`.

## Exercício 10 — Matriz de ocupação

`bool[,] vagas` com 3 linhas (andares) e 8 colunas (vagas), `true` = ocupada. A classe `MapaOcupacao` usa `GetLength(0)` e `GetLength(1)` nos laços: `ContarOcupadas()` percorre a matriz inteira e `ContarOcupadasNoAndar(andar)` soma uma linha. O programa imprime um mapa visual (`X` ocupada, `.` livre) e os totais: andar 1 = 6, andar 2 = 3, andar 3 = 1, **total geral 10 de 24**.

## Exercício 11 — Tipos de valor e tipos de referência

Em C#, um **tipo de valor** como o `double` do valor pago guarda o próprio número na variável: como variável local, ele fica na stack, e atribuir `double copia = valorPago;` copia os 8 bytes, então alterar a cópia não afeta o original. Já um **tipo de referência** como `Veiculo` é criado com `new` no heap gerenciado, e a variável guarda só a referência (o "endereço") para esse objeto. Fazer `Veiculo outra = veiculo;` copia a referência e não o objeto, então as duas variáveis apontam para o mesmo veículo e uma saída registrada por uma aparece na outra (o programa mostra `ReferenceEquals = True`). Isso também explica por que passar um `Veiculo` para um método é barato (só a referência é copiada) e por que o método consegue alterar o objeto original. Quando nenhuma variável, lista ou evento aponta mais para um objeto `Veiculo`, ele fica inalcançável. O **garbage collector** do CLR, que roda automaticamente quando há pressão de memória, identifica esses objetos e libera o espaço no heap, compactando a memória. Por isso em C# não existe `delete`: basta o objeto perder todas as referências ativas. Um ponto de atenção é que um evento inscrito mantém o ouvinte vivo enquanto o veículo existir, então se precisar é bom remover a inscrição com `-=`.

**Por que `PosicaoVaga` é struct:**
`PosicaoVaga` é só um par de inteiros (andar e número), pequeno, imutável (`readonly struct`) e sem identidade própria: duas posições com os mesmos valores são a mesma vaga. Como tipo de valor, ela fica na stack quando é variável local e fica embutida dentro do objeto quando é campo (como em `Reserva`), sem uma alocação separada no heap e sem trabalho extra para o garbage collector. Como `class`, cada posição seria um objeto no heap com cabeçalho e referência. Isso é desperdício para um dado de 8 bytes que é criado e copiado o tempo todo.

---

## Decisões de design

1. **Um projeto, um arquivo por classe/interface**, separados em pastas (`Entidades`, `Interfaces`, `Servicos`, `Excecoes`) com namespace próprio.
2. **`Veiculo` abstrato com construtor `protected`**: ninguém instancia um veículo sem perfil de cobrança.
3. **Encapsulamento mantido do TP2**: campos privados com `_`, `ValorPago` com `set` privado que ignora valores negativos. Agora o valor só é definido pelo próprio `RegistrarSaida`.
4. **Cálculo separado do registro**: `CalcularValorPago()` só calcula (pode ser chamado várias vezes no `Sort`/`Find` sem efeito colateral). Quem guarda o valor e dispara o evento é o `RegistrarSaida`, para que o evento não seja disparado a cada ordenação.
5. **`double` para valores** neste TP porque o Exercício 11 pede essa comparação. No TP2 usei `decimal`, que seria a escolha para dinheiro em produção.
6. **Data fixa nos exemplos** para que a saída seja reproduzível.

---

## Uso de IA

Utilizei um assistente de IA generativa (Claude, da Anthropic) como apoio na organização do projeto, na revisão do código, organização e na redação deste relatório.
Todo o código foi compilado e executado para conferência, e as decisões de projeto (projeto único com um arquivo por classe, fórmula de cobrança de avulsos e mensalistas, separação entre calcular o valor e registrar a saída, uso de struct para a posição da vaga) estão explicadas acima e nos comentários do código.
