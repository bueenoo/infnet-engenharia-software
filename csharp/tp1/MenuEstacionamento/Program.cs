using System;

int opcao = 0;

do
{
    Console.WriteLine("\n================ MENU ESTACIONAMENTO ================");
    Console.WriteLine("1 - Converter Duração (Minutos -> Horas e Minutos)");
    Console.WriteLine("2 - Calcular Tarifa de Estacionamento");
    Console.WriteLine("3 - Classificar Permanência");
    Console.WriteLine("4 - Sair do Sistema");
    Console.WriteLine("=====================================================");
    Console.Write("Escolha uma opção (1-4): ");

    string? entrada = Console.ReadLine();

    
    if (!int.TryParse(entrada, out opcao))
    {
        Console.WriteLine("\n[Erro] Entrada inválida! Digite um número inteiro entre 1 e 4.");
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
            Console.WriteLine("\nEncerrando o sistema de estacionamento... Até logo!");
            break;
        default:
            Console.WriteLine("\n[Erro] Opção inválida! Escolha um número de 1 a 4.");
            break;
    }

} while (opcao != 4);



void ConverterDuracao()
{
    Console.WriteLine("\n--- CONVERSÃO DE DURAÇÃO ---");
    int minutos = LerMinutosValidos();
    if (minutos < 0) return;

    int horas = minutos / 60;
    int minsRestantes = minutos % 60;

    Console.WriteLine($"-> Resultado: {horas}h {minsRestantes}min");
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
        Console.WriteLine($"-> Nota: O valor ultrapassou o teto diário fixo (R$ {tetoDiario:F2}).");
    }
    else if (valorCalculado < tetoDiario)
    {
        Console.WriteLine($"-> Nota: O valor é menor que o teto diário fixo (R$ {tetoDiario:F2}).");
    }
    else
    {
        Console.WriteLine("-> Nota: O valor é exatamente igual ao teto diário fixo.");
    }
}

void ClassificarPermanencia()
{
    Console.WriteLine("\n--- CLASSIFICAÇÃO DE PERMANÊNCIA ---");
    int minutos = LerMinutosValidos();
    if (minutos < 0) return;

    if (minutos <= 60)
    {
        Console.WriteLine("-> Categoria: Permanência rotativa curta (até 1h)");
    }
    else if (minutos <= 360)
    {
        Console.WriteLine("-> Categoria: Permanência rotativa padrão (1h a 6h)");
    }
    else
    {
        Console.WriteLine("-> Categoria: Permanência diária (mais de 6h)");
    }
}


int LerMinutosValidos()
{
    Console.Write("Digite o tempo total em minutos: ");
    if (int.TryParse(Console.ReadLine(), out int minutos) && minutos >= 0)
    {
        return minutos;
    }

    Console.WriteLine("[Erro] Digite apenas números inteiros maiores ou iguais a zero.");
    return -1;
}