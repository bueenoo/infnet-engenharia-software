using System;
using ValorPagoVeiculo.Entidades;

namespace ValorPagoVeiculo;

// Exercício 5 - Propriedade ValorPago que rejeita valores negativos
public class Program
{
    public static void Main()
    {
        Console.WriteLine("=== TESTE DE PROTEÇÃO DO VALOR PAGO ===\n");

        Veiculo veiculo = new Veiculo("ABC1D23", new DateTime(2026, 11, 17, 8, 30, 0), "Carro");

        // 1) Atribuição válida
        veiculo.ValorPago = 25.00m;
        Console.WriteLine($"Valor pago registrado na saída: R$ {veiculo.ValorPago:F2}");

        // 2) Tentativa de atribuição inválida (simula o incidente)
        decimal valorAntes = veiculo.ValorPago;
        Console.WriteLine("Tentando atribuir R$ -10,00 ao valor pago...");
        veiculo.ValorPago = -10.00m;
        Console.WriteLine($"Valor pago após a tentativa: R$ {veiculo.ValorPago:F2}");

        if (veiculo.ValorPago == valorAntes)
        {
            Console.WriteLine("-> OK: o valor negativo foi ignorado e o valor original foi preservado.\n");
        }
        else
        {
            Console.WriteLine("-> [Erro] O valor pago foi alterado para um valor inválido!\n");
        }

        // 3) Zero é permitido (ex.: cortesia / tolerância de poucos minutos)
        Veiculo moto = new Veiculo("BRA3E19", "Moto");
        moto.ValorPago = 0m;
        moto.ValorPago = -5.00m;
        Console.WriteLine($"Moto com cortesia, após tentar -5,00: R$ {moto.ValorPago:F2}");

        Console.WriteLine("\n--- DADOS FINAIS ---");
        veiculo.ExibirDados();
        moto.ExibirDados();
    }
}
