using System;

// variáveis principais
int minutosTotais = 175;      
double valorHora = 10.0;       
double tetoDiario = 25.0;      

//horas cheias a minutos restantes usando / e %
int horasCheias = minutosTotais / 60;      // Divisão inteira obtém as horas completas
int minutosRestantes = minutosTotais % 60; // Operador % obtém o resto em minutos

Console.WriteLine($"Tempo de permanência: {horasCheias}h {minutosRestantes}min");

// 3. Arredondamento para cima sem (Math.Ceiling)
int horasCobradas = horasCheias;

// Sobra
if (minutosRestantes > 0)
{
    horasCobradas++;
}

double valorCalculado = horasCobradas * valorHora;
Console.WriteLine($"Horas cobradas: {horasCobradas}h");
Console.WriteLine($"Valor total calculado: R$ {valorCalculado:F2}");

// 4. Comparação do valor com o teto diário usando operadores relacionais
Console.WriteLine($"Teto diário cadastrado: R$ {tetoDiario:F2}");

if (valorCalculado > tetoDiario)
{
    Console.WriteLine("Resultado: O valor calculado é MAIOR que o teto diário.");
}
else if (valorCalculado < tetoDiario)
{
    Console.WriteLine("Resultado: O valor calculado é MENOR que o teto diário.");
}
else
{
    Console.WriteLine("Resultado: O valor calculado é IGUAL ao teto diário.");
}
