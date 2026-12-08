using System;

namespace CadastroVeiculo.Entidades;

// Representa um veículo estacionado como uma entidade própria.
// Os campos são privados: quem está fora da classe só lê os dados
// pelas propriedades, sem conseguir alterá-los diretamente.
public class Veiculo
{
    private string _placa;
    private DateTime _horarioEntrada;
    private string _tipo;

    // Construtor completo: recebe placa, horário de entrada e tipo
    public Veiculo(string placa, DateTime horarioEntrada, string tipo)
    {
        _placa = placa;
        _horarioEntrada = horarioEntrada;
        _tipo = tipo;
    }

    // Construtor simplificado: o horário de entrada é o momento atual.
    // Reaproveita o construtor completo com ": this(...)" para não duplicar código.
    public Veiculo(string placa, string tipo) : this(placa, DateTime.Now, tipo)
    {
    }

    public string Placa => _placa;
    public DateTime HorarioEntrada => _horarioEntrada;
    public string Tipo => _tipo;

    public void ExibirDados()
    {
        Console.WriteLine($"-> Placa: {Placa} | Tipo: {Tipo} | Entrada: {HorarioEntrada:dd/MM/yyyy HH:mm:ss}");
    }
}
