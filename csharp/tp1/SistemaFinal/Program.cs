/*
 * Relatorio do projeto:
 * 1. Estruturação modular com funções dedicadas para reaproveitamento de código e facilidade de manutenção.
 * 2. Validação defensiva de dados usando int.TryParse para evitar travamentos por digitação incorreta.
 * 3. Menu interativo com laço do-while e direcionamento do fluxo de opções via instrução switch.
 * 4. Implementação manual de regras de negócio (arredondamento de hora cheia e limite por teto diário).
 */

using System;

int opcao = 0;


do
{
    Console.WriteLine("\n================ SISTEMA DE ESTACIONAMENTO ================");
    Console.WriteLine("1 - Converter Duração (Minutos -> Horas e Minutos)");
    Console.WriteLine("2 - Calcular Tarifa de Estacionamento");
    Console.WriteLine("3 - Classificar Permanência do Veículo");
    Console.WriteLine("4 - Sobre o Sistema (.NET & Multiplataforma)");
    Console.WriteLine("5 - Sair");
    Console.WriteLine("==========================================================");
    Console.Write("Escolha uma opção (1-5): ");

    string? entrada = Console.ReadLine();

    if (!int.TryParse(entrada, out opcao))
    {
        Console.WriteLine("\n[Erro] Entrada inválida! Digite um número inteiro de 1 a 5.");
        continue;
    }

    switch (opcao)
    {
        case 1:
            ConverterDuracao();
            break;
        case 2:
            CalcularTarifa();
            break;
        case 3:
            ClassificarPermanencia();
            break;
        case 4:
            ExibirSobre();
            break;
        case 5:
            Console.WriteLine("\nEncerrando o sistema de estacionamento... Até logo!");
            break;
        default:
            Console.WriteLine("\n[Erro] Opção inválida! Escolha um número entre 1 e 5.");
            break;
    }

} while (opcao != 5);


void ConverterDuracao()
{
    Console.WriteLine("\n--- CONVERSÃO DE DURAÇÃO ---");
    int minutos = LerMinutosValidos();
    if (minutos < 0) return;

    int horas = minutos / 60;
    int minsRestantes = minutos % 60;

    Console.WriteLine($"-> Tempo total: {horas}h {minsRestantes}min");
}

void CalcularTarifa()
{
    Console.WriteLine("\n--- CÁLCULO DE TARIFA ---");
    int minutos = LerMinutosValidos();
    if (minutos < 0) return;

    double valorHora = 10.0;
    double tetoDiario = 25.0;

    int horasCheias = minutos / 60;
    int minutosRestantes = minutos % 60;

    
    int horasCobradas = horasCheias;
    if (minutosRestantes > 0)
    {
        horasCobradas++;
    }

    double valorCalculado = horasCobradas * valorHora;

    Console.WriteLine($"-> Horas cobradas: {horasCobradas}h");
    Console.WriteLine($"-> Valor calculado: R$ {valorCalculado:F2}");

    if (valorCalculado > tetoDiario)
    {
        Console.WriteLine($"-> Comparação: O valor calculado ultrapassa o teto diário de R$ {tetoDiario:F2}.");
    }
    else if (valorCalculado < tetoDiario)
    {
        Console.WriteLine($"-> Comparação: O valor calculado é menor que o teto diário de R$ {tetoDiario:F2}.");
    }
    else
    {
        Console.WriteLine($"-> Comparação: O valor é exatamente igual ao teto diário de R$ {tetoDiario:F2}.");
    }
}

void ClassificarPermanencia()
{
    Console.WriteLine("\n--- CLASSIFICAÇÃO DE PERMANÊNCIA ---");
    int minutos = LerMinutosValidos();
    if (minutos < 0) return;

    if (minutos <= 60)
    {
        Console.WriteLine("-> Categoria: Permanência rotativa curta (até 1h - paradas rápidas)");
    }
    else if (minutos <= 360)
    {
        Console.WriteLine("-> Categoria: Permanência rotativa padrão (1h a 6h - compras/trabalho)");
    }
    else
    {
        Console.WriteLine("-> Categoria: Permanência diária (mais de 6h - tempo prolongado)");
    }
}

void ExibirSobre()
{
    Console.WriteLine("\n--- SOBRE O SISTEMA ---");
    Console.WriteLine($"Versão do .NET em execução: {Environment.Version}");
    Console.WriteLine("Explicação de Portabilidade:");
    Console.WriteLine("Este programa roda da mesma forma no Windows, Linux ou macOS porque o compilador ");
    Console.WriteLine("C# gera um código intermediário universal (IL). Quando executamos o sistema em ");
    Console.WriteLine("qualquer computador, o motor do .NET (CLR) instalado naquela máquina traduz essa ");
    Console.WriteLine("IL para o código de máquina nativo na hora em que o programa está rodando (JIT).");
}

int LerMinutosValidos()
{
    Console.Write("Digite o tempo total de permanência (em minutos): ");
    if (int.TryParse(Console.ReadLine(), out int minutos) && minutos >= 0)
    {
        return minutos;
    }

    Console.WriteLine("[Erro] Digite apenas valores inteiros maiores ou iguais a zero.");
    return -1;
}