using System;

// Exercício 2 - Resumo diário formatado
// A gerente cola o resumo direto no relatório, então os números já saem
// formatados pelo próprio programa (média sempre com duas casas decimais).

Console.WriteLine("=== RESUMO DIÁRIO DE TICKETS ===");

// Conjunto 1: média com muitas casas decimais (será arredondada para 2)
ImprimirResumo("17/11/2026", 128, 2.45678);

// Conjunto 2: média "redonda" (ganha os zeros para manter o padrão)
ImprimirResumo("18/11/2026", 45, 3);

// Conjunto 3: média com apenas uma casa decimal
ImprimirResumo("19/11/2026", 310, 1.5);


// Imprime o resumo usando interpolação com especificador de formato:
// :F2 -> exatamente duas casas decimais
// :D3 -> total de tickets sempre com 3 dígitos, alinhando as colunas
void ImprimirResumo(string data, int totalTickets, double mediaHoras)
{
    Console.WriteLine("\n----------------------------------------------------");
    Console.WriteLine($"Data: {data}");
    Console.WriteLine($"Tickets processados: {totalTickets:D3} | Permanência média: {mediaHoras:F2} h");
}
