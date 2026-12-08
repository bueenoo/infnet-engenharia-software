Console.Write("Digite o tempo total de permanência do veículo (em minutos): ");
string? entrada = Console.ReadLine();

// Conversão e verificação de entrada válida
if (int.TryParse(entrada, out int minutos))
{
    // minutos negativos
    if (minutos < 0)
    {
        Console.WriteLine("Erro: O tempo de permanência não pode ser um número negativo. Digite um valor válido.");
    }
    else
    {
        
        // 1. Até 1 hora (60 min) é a "rotativa curta", pra atender quem só precisa resolver algo rápido.
        // 2. Entre 1h e 6h (360 min) entra na "rotativa padrão", cobrindo o fluxo normal de clientes durante o dia.
        // 3. Passou de 6 horas, já consideramos "diária", pois o veículo ocupou a vaga por um longo período.

        if (minutos <= 60)
        {
            Console.WriteLine("Categoria: Permanência rotativa curta");
        }
        else if (minutos <= 360)
        {
            Console.WriteLine("Categoria: Permanência rotativa padrão");
        }
        else
        {
            Console.WriteLine("Categoria: Permanência diária");
        }
    }
}
else
{
    Console.WriteLine("Erro: Digite apenas números inteiros válidos.");
}