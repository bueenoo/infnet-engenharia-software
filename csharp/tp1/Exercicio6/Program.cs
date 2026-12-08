using System;


int totalCurta = 0;
int totalPadrao = 0;
int totalDiaria = 0;

bool emExecucao = true;

Console.WriteLine("=== SISTEMA DE CLASSIFICAÇÃO DE PERMANÊNCIA ===");
Console.WriteLine("Digite o tempo em minutos ou -1 para encerrar o turno.\n");


while (emExecucao)
{
    Console.Write("Digite o tempo de permanência (minutos): ");
    string? entrada = Console.ReadLine();

    if (int.TryParse(entrada, out int minutos))
    {
       
        if (minutos == -1)
        {
            emExecucao = false;
            Console.WriteLine("\nEncerrando o turno...");
        }
        else if (minutos < -1)
        {
            Console.WriteLine("Erro: Digite um valor de minutos válido (ou -1 para sair).\n");
        }
        else
        {
            
            if (minutos <= 60)
            {
                Console.WriteLine("-> Categoria: Permanência rotativa curta\n");
                totalCurta++;
            }
            else if (minutos <= 360)
            {
                Console.WriteLine("-> Categoria: Permanência rotativa padrão\n");
                totalPadrao++;
            }
            else
            {
                Console.WriteLine("-> Categoria: Permanência diária\n");
                totalDiaria++;
            }
        }
    }
    else
    {
        Console.WriteLine("Erro: Por favor, digite apenas números inteiros.\n");
    }
}


Console.WriteLine("\n================ RELATÓRIO DO TURNO ================");
Console.WriteLine($"Veículos em Permanência Curta : {totalCurta}");
Console.WriteLine($"Veículos em Permanência Padrão: {totalPadrao}");
Console.WriteLine($"Veículos em Diária            : {totalDiaria}");
Console.WriteLine($"Total geral de veículos       : {totalCurta + totalPadrao + totalDiaria}");
Console.WriteLine("====================================================");