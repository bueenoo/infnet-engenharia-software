using System;
using CadastroVeiculo.Entidades;

namespace CadastroVeiculo;

// Exercício 4 - Classe Veiculo em arquivo e namespace próprios
public class Program
{
    public static void Main()
    {
        Console.WriteLine("=== CADASTRO DE VEÍCULOS ===\n");

        // Construtor completo (placa, horário de entrada, tipo)
        Veiculo carro = new Veiculo("ABC1D23", new DateTime(2026, 11, 17, 8, 30, 0), "Carro");
        Veiculo caminhonete = new Veiculo("RIO2A18", new DateTime(2026, 11, 17, 9, 15, 0), "Caminhonete");

        // Construtor simplificado (placa, tipo) -> entrada = DateTime.Now
        Veiculo moto = new Veiculo("BRA3E19", "Moto");
        Veiculo van = new Veiculo("SPA4F56", "Van");

        Veiculo[] veiculos = { carro, caminhonete, moto, van };

        foreach (Veiculo veiculo in veiculos)
        {
            veiculo.ExibirDados();
        }

        Console.WriteLine($"\nTotal de veículos cadastrados: {veiculos.Length}");
    }
}
