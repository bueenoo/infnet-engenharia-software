namespace EstacionamentoPOO.Entidades;

// Exercício 2 - Veículo mensalista: valor fixo mensal, independente do tempo de cada visita.
public class VeiculoMensalista : Veiculo
{
    private readonly double _valorMensal;

    public VeiculoMensalista(string placa, DateTime horarioEntrada, string tipo, double valorMensal)
        : base(placa, horarioEntrada, tipo)
    {
        _valorMensal = valorMensal > 0 ? valorMensal : 0;
    }

    public double ValorMensal => _valorMensal;

    public override string Perfil => "Mensalista";

    // O tempo de permanência não entra no cálculo: o valor é sempre a mensalidade.
    public override double CalcularValorPago()
    {
        return _valorMensal;
    }

    // Complementa o status da classe base com a informação do plano.
    public override string ObterStatus()
    {
        return base.ObterStatus() + $" [plano mensal de R$ {_valorMensal:F2}]";
    }
}
