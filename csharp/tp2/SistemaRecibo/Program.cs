using System;
using SistemaRecibo.Entidades;

namespace SistemaRecibo;

// Exercício 6 - Recibo de saída imutável com record
public class Program
{
    public static void Main()
    {
        Console.WriteLine("=== EMISSÃO DE RECIBO DE SAÍDA ===\n");

        // Veículo já existente, com o valor pago definido na saída
        Veiculo veiculo = new Veiculo("ABC1D23", new DateTime(2026, 11, 17, 8, 30, 0), "Carro");
        veiculo.ValorPago = 25.00m;
        veiculo.ExibirDados();

        // Cria o recibo a partir dos dados do veículo (apenas leitura via propriedades públicas)
        ReciboSaida recibo = new ReciboSaida(veiculo.Placa, veiculo.ValorPago);

        Console.WriteLine("\n---------------- RECIBO DE SAÍDA ----------------");
        Console.WriteLine($"Placa do veículo : {recibo.Placa}");
        Console.WriteLine($"Valor final pago : R$ {recibo.ValorFinalPago:F2}");
        Console.WriteLine("-------------------------------------------------");

        // ToString() gerado automaticamente pelo record
        Console.WriteLine($"\nToString() do record: {recibo}");

        // Imutabilidade: a linha abaixo NÃO compila (propriedade init-only)
        // recibo.ValorFinalPago = 0m;   // erro CS8852

        // Para "corrigir" um recibo é preciso gerar OUTRO com "with";
        // o original continua intacto.
        ReciboSaida reciboCorrigido = recibo with { ValorFinalPago = 20.00m };
        Console.WriteLine($"Recibo original    : {recibo}");
        Console.WriteLine($"Cópia com 'with'   : {reciboCorrigido}");

        // Igualdade por valor: dois recibos com os mesmos dados são iguais
        ReciboSaida mesmoRecibo = new ReciboSaida("ABC1D23", 25.00m);
        Console.WriteLine($"\nrecibo == mesmoRecibo ? {recibo == mesmoRecibo}");
    }
}
