namespace EstacionamentoPOO.Entidades;

// Exercício 1 - Veículo avulso: paga por hora a cada visita.
public class VeiculoAvulso : Veiculo
{
    private readonly double _valorHora;

    // base(...) inicializa os campos herdados de Veiculo ANTES do corpo deste construtor.
    public VeiculoAvulso(string placa, DateTime horarioEntrada, string tipo, double valorHora)
        : base(placa, horarioEntrada, tipo)
    {
        _valorHora = valorHora > 0 ? valorHora : 0;
    }

    public double ValorHora => _valorHora;

    public override string Perfil => "Avulso";

    // Mesma regra do TP1: hora iniciada conta como hora cheia (arredonda para cima),
    // usando / e % em vez de Math.Ceiling.
    public override double CalcularValorPago()
    {
        int minutos = MinutosPermanencia;
        int horasCobradas = minutos / 60;

        if (minutos % 60 > 0)
        {
            horasCobradas++;
        }

        return horasCobradas * _valorHora;
    }
}
