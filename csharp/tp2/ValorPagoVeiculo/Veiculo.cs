using System;

namespace ValorPagoVeiculo.Entidades;

// Entidade Veiculo com o valor pago na saída protegido por encapsulamento.
public class Veiculo
{
    private string _placa;
    private DateTime _horarioEntrada;
    private string _tipo;

    // Campo privado: nenhum código fora da classe consegue escrever aqui direto.
    // decimal é o tipo indicado para dinheiro (não tem erros de arredondamento do double).
    private decimal _valorPago;

    public Veiculo(string placa, DateTime horarioEntrada, string tipo)
    {
        _placa = placa;
        _horarioEntrada = horarioEntrada;
        _tipo = tipo;
    }

    public Veiculo(string placa, string tipo) : this(placa, DateTime.Now, tipo)
    {
    }

    public string Placa => _placa;
    public DateTime HorarioEntrada => _horarioEntrada;
    public string Tipo => _tipo;

    // get público: qualquer parte do sistema pode consultar o valor.
    // set com regra: valores negativos são ignorados e o valor anterior é mantido,
    // sem lançar exceção (foi isso que corrompeu o faturamento no incidente).
    public decimal ValorPago
    {
        get { return _valorPago; }
        set
        {
            if (value >= 0)
            {
                _valorPago = value;
            }
        }
    }

    public void ExibirDados()
    {
        Console.WriteLine($"-> Placa: {Placa} | Tipo: {Tipo} | Entrada: {HorarioEntrada:dd/MM/yyyy HH:mm} | Valor pago: R$ {ValorPago:F2}");
    }
}
