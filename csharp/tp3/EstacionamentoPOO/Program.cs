using EstacionamentoPOO.Entidades;
using EstacionamentoPOO.Excecoes;
using EstacionamentoPOO.Interfaces;
using EstacionamentoPOO.Servicos;

namespace EstacionamentoPOO;

// TP3 - Sistema de estacionamento com herança, polimorfismo, interfaces,
// delegates/eventos, lambdas, exceções, arrays e tipos de valor/referência.
// Cada exercício é executado por um método próprio, na ordem do enunciado.
public class Program
{
    // Data fixa para os exemplos, assim a saída é sempre a mesma em qualquer execução.
    private static readonly DateTime Hoje = new DateTime(2026, 12, 3);

    // Exercício 7 - Action<string> usada para logar eventos em vários pontos do sistema.
    private static readonly Action<string> Log = mensagem => Console.WriteLine($"[LOG] {mensagem}");

    public static void Main()
    {
        Exercicio01_HerancaVeiculoAvulso();
        Exercicio02_ClasseAbstrataEMensalista();
        List<Veiculo> saidasDoDia = Exercicio03_ReceitaPolimorfica();
        Exercicio04_InterfaceMonitoravel(saidasDoDia);
        Exercicio05_OrdenacaoEBuscaComLambda(saidasDoDia);
        Exercicio06_EventoSaidaRegistrada();
        Exercicio07_FuncEAction(saidasDoDia);
        Exercicio08_ExcecaoCustomizada();
        Exercicio09_PadraoTryXxx();
        Exercicio10_MatrizDeOcupacao();
        Exercicio11_TiposDeValorEReferencia();
    }

    private static void Titulo(string texto)
    {
        Console.WriteLine();
        Console.WriteLine(new string('=', 70));
        Console.WriteLine(texto);
        Console.WriteLine(new string('=', 70));
    }

    // ------------------------------------------------------------------
    private static void Exercicio01_HerancaVeiculoAvulso()
    {
        Titulo("EXERCÍCIO 1 - VeiculoAvulso herda de Veiculo");

        VeiculoAvulso carro = new VeiculoAvulso("abc1d23", Hoje.AddHours(8), "Carro", 10.00);
        VeiculoAvulso moto = new VeiculoAvulso(" rio2a18 ", Hoje.AddHours(9).AddMinutes(10), "Moto", 5.00);

        carro.RegistrarSaida(Hoje.AddHours(10).AddMinutes(15)); // 135 min -> 3 horas cobradas
        moto.RegistrarSaida(Hoje.AddHours(10));                 //  50 min -> 1 hora cobrada

        foreach (VeiculoAvulso avulso in new[] { carro, moto })
        {
            Console.WriteLine($"{avulso.Placa}: {avulso.MinutosPermanencia} min a R$ {avulso.ValorHora:F2}/h " +
                              $"-> valor devido R$ {avulso.CalcularValorPago():F2}");
        }
    }

    // ------------------------------------------------------------------
    private static void Exercicio02_ClasseAbstrataEMensalista()
    {
        Titulo("EXERCÍCIO 2 - Veiculo abstract + VeiculoMensalista");

        // A linha abaixo não compila mais (erro CS0144: não é possível criar
        // uma instância da classe abstrata 'Veiculo'):
        // Veiculo generico = new Veiculo("XYZ9Z99", Hoje, "Carro");

        VeiculoMensalista visitaCurta = new VeiculoMensalista("SPA4F56", Hoje.AddHours(8), "Carro", 250.00);
        VeiculoMensalista visitaLonga = new VeiculoMensalista("SPA4F56", Hoje.AddHours(8), "Carro", 250.00);

        visitaCurta.RegistrarSaida(Hoje.AddHours(8).AddMinutes(20));
        visitaLonga.RegistrarSaida(Hoje.AddHours(19));

        Console.WriteLine($"Mensalista, visita de {visitaCurta.MinutosPermanencia,3} min -> R$ {visitaCurta.CalcularValorPago():F2}");
        Console.WriteLine($"Mensalista, visita de {visitaLonga.MinutosPermanencia,3} min -> R$ {visitaLonga.CalcularValorPago():F2}");
        Console.WriteLine("O valor do mensalista não depende do tempo de permanência.");
    }

    // ------------------------------------------------------------------
    private static List<Veiculo> CriarSaidasDoDia()
    {
        List<Veiculo> veiculos = new List<Veiculo>
        {
            new VeiculoAvulso("ABC1D23", Hoje.AddHours(8), "Carro", 10.00),
            new VeiculoAvulso("RIO2A18", Hoje.AddHours(9).AddMinutes(10), "Moto", 5.00),
            new VeiculoAvulso("BRA3E19", Hoje.AddHours(7).AddMinutes(30), "Carro", 10.00),
            new VeiculoMensalista("SPA4F56", Hoje.AddHours(8), "Carro", 250.00),
            new VeiculoMensalista("MGX7H89", Hoje.AddHours(12), "Moto", 120.00),
        };

        // Horários de saída de cada um, na mesma ordem da lista.
        DateTime[] saidas =
        {
            Hoje.AddHours(10).AddMinutes(15), // 135 min
            Hoje.AddHours(9).AddMinutes(50),  //  40 min
            Hoje.AddHours(13).AddMinutes(5),  // 335 min
            Hoje.AddHours(18),                // 600 min
            Hoje.AddHours(12).AddMinutes(45), //  45 min
        };

        for (int i = 0; i < veiculos.Count; i++)
        {
            veiculos[i].RegistrarSaida(saidas[i]);
        }

        return veiculos;
    }

    private static List<Veiculo> Exercicio03_ReceitaPolimorfica()
    {
        Titulo("EXERCÍCIO 3 - Receita do dia com polimorfismo");

        List<Veiculo> saidasDoDia = CriarSaidasDoDia();
        double receitaTotal = 0;

        foreach (Veiculo veiculo in saidasDoDia)
        {
            // Referência do tipo Veiculo, sem cast: o runtime escolhe o override certo.
            double valor = veiculo.CalcularValorPago();
            receitaTotal += valor;
            Console.WriteLine($"{veiculo.Placa} ({veiculo.GetType().Name,-17}) -> R$ {valor,7:F2}");
        }

        Console.WriteLine($"Receita total do dia: R$ {receitaTotal:F2}");
        return saidasDoDia;
    }

    // ------------------------------------------------------------------
    private static void Exercicio04_InterfaceMonitoravel(List<Veiculo> saidasDoDia)
    {
        Titulo("EXERCÍCIO 4 - Interface IMonitoravel com is / as");

        Veiculo noPatio = new VeiculoAvulso("PRK0A01", DateTime.Now.AddMinutes(-30), "Carro", 10.00);
        Reserva reserva = new Reserva("res5b77", Hoje.AddDays(1).AddHours(9), new PosicaoVaga(2, 7));

        ExibirStatusSeMonitoravel(saidasDoDia[3]);    // Veiculo que já saiu
        ExibirStatusSeMonitoravel(noPatio);           // Veiculo ainda no pátio
        ExibirStatusSeMonitoravel(reserva);           // Reserva (não é Veiculo)
        ExibirStatusSeMonitoravel("texto qualquer");  // string não implementa a interface
        ExibirStatusSeMonitoravel(42);                // int também não
    }

    private static void ExibirStatusSeMonitoravel(object objeto)
    {
        if (objeto is IMonitoravel)
        {
            IMonitoravel? monitoravel = objeto as IMonitoravel;
            Console.WriteLine($"[{objeto.GetType().Name}] {monitoravel!.ObterStatus()}");
        }
        else
        {
            Console.WriteLine($"[{objeto.GetType().Name}] não implementa IMonitoravel - status indisponível.");
        }
    }

    // ------------------------------------------------------------------
    private static void Exercicio05_OrdenacaoEBuscaComLambda(List<Veiculo> saidasDoDia)
    {
        Titulo("EXERCÍCIO 5 - Sort e Find com expressões lambda");

        // Comparison<Veiculo>: b comparado com a -> ordem decrescente de valor.
        saidasDoDia.Sort((a, b) => b.CalcularValorPago().CompareTo(a.CalcularValorPago()));
        Console.WriteLine("Ordenado por valor pago (maior -> menor):");
        saidasDoDia.ForEach(v => Console.WriteLine($"  {v}"));

        // Outro critério, sem escrever um método de ordenação novo.
        saidasDoDia.Sort((a, b) => b.MinutosPermanencia.CompareTo(a.MinutosPermanencia));
        Console.WriteLine("\nOrdenado por tempo de permanência (maior -> menor):");
        saidasDoDia.ForEach(v => Console.WriteLine($"  {v}"));

        // Volta para a ordem por valor, que é a usada no relatório da gerente.
        saidasDoDia.Sort((a, b) => b.CalcularValorPago().CompareTo(a.CalcularValorPago()));

        // Predicate<Veiculo>: primeiro veículo com valor acima do limite.
        double limite = 50.00;
        Veiculo? encontrado = saidasDoDia.Find(v => v.CalcularValorPago() > limite);
        Console.WriteLine(encontrado is null
            ? $"\nNenhum veículo pagou mais de R$ {limite:F2}."
            : $"\nPrimeiro veículo com valor acima de R$ {limite:F2}: {encontrado.Placa} (R$ {encontrado.CalcularValorPago():F2})");

        // Mesmo Find, agora só entre avulsos.
        Veiculo? avulsoCaro = saidasDoDia.Find(v => v is VeiculoAvulso && v.CalcularValorPago() > limite);
        Console.WriteLine(avulsoCaro is null
            ? $"Nenhum avulso pagou mais de R$ {limite:F2}."
            : $"Primeiro AVULSO acima de R$ {limite:F2}: {avulsoCaro.Placa} (R$ {avulsoCaro.CalcularValorPago():F2})");
    }

    // ------------------------------------------------------------------
    private static void Exercicio06_EventoSaidaRegistrada()
    {
        Titulo("EXERCÍCIO 6 - Evento SaidaRegistrada + Portaria");

        Veiculo carro = new VeiculoAvulso("KLM2C34", Hoje.AddHours(14), "Carro", 10.00);
        Veiculo moto = new VeiculoAvulso("NOP5D67", Hoje.AddHours(15), "Moto", 5.00);
        Veiculo mensalista = new VeiculoMensalista("QRS8E90", Hoje.AddHours(7), "Carro", 250.00);

        Portaria portaria = new Portaria("PORTARIA");
        portaria.Monitorar(carro, moto, mensalista);

        Console.WriteLine("Registrando saídas...");
        carro.RegistrarSaida(Hoje.AddHours(16).AddMinutes(5));  // 125 min -> 3h
        moto.RegistrarSaida(Hoje.AddHours(15).AddMinutes(30));  //  30 min -> 1h
        mensalista.RegistrarSaida(Hoje.AddHours(17));
    }

    // ------------------------------------------------------------------
    private static void Exercicio07_FuncEAction(List<Veiculo> saidasDoDia)
    {
        Titulo("EXERCÍCIO 7 - Func<Veiculo, bool> e Action<string>");

        // Critério de hoje: avulsos com valor pago acima de R$ 20,00.
        double limite = 20.00;
        Func<Veiculo, bool> avulsoAcimaDoLimite = v => v is VeiculoAvulso && v.CalcularValorPago() > limite;

        List<Veiculo> filtrados = FiltroVeiculos.Filtrar(saidasDoDia, avulsoAcimaDoLimite);
        Log($"Filtro 'avulso acima de R$ {limite:F2}' aplicado: {filtrados.Count} de {saidasDoDia.Count} veículo(s) selecionado(s).");
        filtrados.ForEach(v => Console.WriteLine($"  {v}"));

        // Critério de amanhã: basta outra lambda, o método Filtrar é o mesmo.
        Func<Veiculo, bool> permanenciaLonga = v => v.MinutosPermanencia > 300;
        List<Veiculo> longos = FiltroVeiculos.Filtrar(saidasDoDia, permanenciaLonga);
        Log($"Filtro 'permanência acima de 5h' aplicado: {longos.Count} veículo(s) selecionado(s).");
        longos.ForEach(v => Console.WriteLine($"  {v}"));

        // A mesma Action<string> inscrita no evento do Exercício 6.
        Veiculo visitante = new VeiculoAvulso("TUV1F23", Hoje.AddHours(18), "Carro", 10.00);
        Portaria portaria = new Portaria("PORTARIA");
        portaria.Monitorar(visitante);
        visitante.SaidaRegistrada += v => Log($"Evento SaidaRegistrada disparado para {v.Placa} (R$ {v.ValorPago:F2}).");
        visitante.RegistrarSaida(Hoje.AddHours(19).AddMinutes(40));

        Log("Relatório de filtros concluído.");
    }

    // ------------------------------------------------------------------
    private static void Exercicio08_ExcecaoCustomizada()
    {
        Titulo("EXERCÍCIO 8 - VagaIndisponivelException");

        ControleVagas controle = new ControleVagas();
        Veiculo primeiro = new VeiculoAvulso("WXY4G56", Hoje.AddHours(10), "Carro", 10.00);
        Veiculo segundo = new VeiculoMensalista("ZAB7H89", Hoje.AddHours(10).AddMinutes(5), "Carro", 250.00);

        try
        {
            controle.RegistrarEntrada(primeiro, 12);
            controle.RegistrarEntrada(segundo, 12); // mesma vaga -> exceção
            Console.WriteLine("Esta linha não é executada.");
        }
        catch (VagaIndisponivelException ex)
        {
            Console.WriteLine($"Não foi possível registrar {segundo.Placa}: {ex.Message}");
            Console.WriteLine("Por favor, escolha outra vaga livre.");
        }
        finally
        {
            Console.WriteLine($"Tentativa de registro concluída (vagas ocupadas: {controle.TotalOcupadas}).");
        }
    }

    // ------------------------------------------------------------------
    private static void Exercicio09_PadraoTryXxx()
    {
        Titulo("EXERCÍCIO 9 - TentarConverterMinutos (padrão TryXxx)");

        string?[] entradasDaPlanilha = { "135", "abc", "", "  90 ", "12,5", "-20", null };

        foreach (string? entrada in entradasDaPlanilha)
        {
            string exibicao = entrada is null ? "null" : $"\"{entrada}\"";

            if (ConversorPlanilha.TentarConverterMinutos(entrada, out int minutos))
            {
                Console.WriteLine($"{exibicao,-8} -> OK: {minutos} minuto(s)");
            }
            else
            {
                Console.WriteLine($"{exibicao,-8} -> valor inválido, linha marcada para revisão manual");
            }
        }
    }

    // ------------------------------------------------------------------
    private static void Exercicio10_MatrizDeOcupacao()
    {
        Titulo("EXERCÍCIO 10 - Matriz de ocupação (3 andares x 8 vagas)");

        bool[,] vagas =
        {
            { true,  true,  false, true,  true,  false, true,  true  }, // 1º andar
            { false, true,  false, false, true,  false, false, true  }, // 2º andar
            { false, false, false, true,  false, false, false, false }, // 3º andar
        };

        MapaOcupacao mapa = new MapaOcupacao(vagas);
        mapa.ImprimirMapa();

        Console.WriteLine();
        for (int andar = 0; andar < mapa.Andares; andar++)
        {
            Console.WriteLine($"Total ocupado no andar {andar + 1}: {mapa.ContarOcupadasNoAndar(andar)}");
        }

        int capacidade = mapa.Andares * mapa.VagasPorAndar;
        int ocupadas = mapa.ContarOcupadas();
        Console.WriteLine($"Total geral: {ocupadas} de {capacidade} vagas ocupadas ({capacidade - ocupadas} livres).");
    }

    // ------------------------------------------------------------------
    private static void Exercicio11_TiposDeValorEReferencia()
    {
        Titulo("EXERCÍCIO 11 - Tipos de valor x tipos de referência");

        // double (tipo de valor): a atribuição COPIA o número.
        double valorPago = 30.00;
        double copiaDoValor = valorPago;
        copiaDoValor += 10.00;
        Console.WriteLine($"double  -> original: {valorPago:F2} | cópia alterada: {copiaDoValor:F2} (original intacto)");

        // Veiculo (tipo de referência): a atribuição copia só a referência, os dois apontam para o MESMO objeto.
        Veiculo veiculo = new VeiculoAvulso("CDE5I67", Hoje.AddHours(8), "Carro", 10.00);
        Veiculo outraReferencia = veiculo;
        outraReferencia.RegistrarSaida(Hoje.AddHours(9).AddMinutes(30));
        Console.WriteLine($"Veiculo -> saída registrada por 'outraReferencia', lida por 'veiculo': R$ {veiculo.ValorPago:F2}");
        Console.WriteLine($"           mesmo objeto? {ReferenceEquals(veiculo, outraReferencia)}");

        // struct PosicaoVaga (tipo de valor): a cópia é independente.
        PosicaoVaga posicao = new PosicaoVaga(1, 5);
        PosicaoVaga outraPosicao = posicao;
        outraPosicao = new PosicaoVaga(3, 8);
        Console.WriteLine($"struct  -> original: {posicao} | cópia: {outraPosicao}");

        // Sem nenhuma referência ativa, o objeto Veiculo fica elegível para o garbage collector,
        // que libera a memória do heap quando achar necessário (não há "delete" em C#).
        veiculo = null!;
        outraReferencia = null!;
        Console.WriteLine("Referências anuladas: o objeto Veiculo agora pode ser recolhido pelo GC.");
    }
}
