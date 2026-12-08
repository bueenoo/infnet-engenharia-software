using System;

// Exercício 1 - Normalização de placas
// Operadores digitam a placa de formas diferentes (minúsculas, espaços extras),
// então antes de aceitar a placa o sistema padroniza o texto.

Console.WriteLine("=== NORMALIZAÇÃO DE PLACAS ===\n");

// Entradas de teste: já normalizada, com espaços extras, em minúsculas e mista
string[] placasDigitadas = { "ABC1D23", "   RIO2A18   ", "bra3e19", "  sPa4f56 " };

foreach (string placaDigitada in placasDigitadas)
{
    string placa = NormalizarPlaca(placaDigitada);

    Console.WriteLine($"Entrada original : \"{placaDigitada}\"");
    Console.WriteLine($"Placa normalizada: {placa}\n");
}


// Remove os espaços das extremidades (Trim) e deixa as letras em maiúsculas (ToUpper)
string NormalizarPlaca(string placa)
{
    return placa.Trim().ToUpper();
}
