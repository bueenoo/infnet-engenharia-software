using System;

// Exercício 3 - Extração da lógica para métodos próprios
// O programa principal só chama NormalizarPlaca e PlacaValida,
// deixando cada regra isolada e fácil de reaproveitar.

Console.WriteLine("=== VALIDAÇÃO DE PLACAS (PADRÃO MERCOSUL) ===\n");

string[] placasDigitadas =
{
    "ABC1D23",      // válida, já normalizada
    "   RIO2A18   ",// válida, com espaços extras
    "bra3e19",      // válida, em minúsculas
    "ABC1234",      // inválida: padrão antigo (5ª posição é dígito)
    "AB12C34",      // inválida: 3ª posição é dígito
    "ABC1D2",       // inválida: tamanho errado (6 caracteres)
    "ABC 1D23"      // inválida: espaço no meio (Trim só remove das pontas)
};

foreach (string placaDigitada in placasDigitadas)
{
    string placa = NormalizarPlaca(placaDigitada);

    if (PlacaValida(placa))
    {
        Console.WriteLine($"-> Placa normalizada: {placa} [VÁLIDA]");
    }
    else
    {
        Console.WriteLine($"-> Placa normalizada: {placa} [Erro] Fora do padrão Mercosul (ex.: ABC1D23)");
    }
}


// Remove os espaços das extremidades e deixa as letras em maiúsculas
string NormalizarPlaca(string placa)
{
    return placa.Trim().ToUpper();
}

// Padrão Mercosul: L L L D L D D (L = letra, D = dígito), exemplo ABC1D23
// Sem expressões regulares: confere o tamanho e depois cada posição.
bool PlacaValida(string placa)
{
    if (placa.Length != 7)
    {
        return false;
    }

    // Posições 0, 1 e 2 -> letras
    for (int i = 0; i < 3; i++)
    {
        if (!char.IsLetter(placa[i]))
        {
            return false;
        }
    }

    // Posição 3 -> dígito | Posição 4 -> letra
    if (!char.IsDigit(placa[3]) || !char.IsLetter(placa[4]))
    {
        return false;
    }

    // Posições 5 e 6 -> dígitos
    if (!char.IsDigit(placa[5]) || !char.IsDigit(placa[6]))
    {
        return false;
    }

    return true;
}
