using EstacionamentoPOO.Interfaces;

namespace EstacionamentoPOO.Entidades;

// Exercício 2 - Veiculo agora é abstract: não pode mais ser instanciado diretamente.
// Todo veículo real é VeiculoAvulso ou VeiculoMensalista.
// Exercício 4 - Implementa IMonitoravel.
// Exercício 6 - Declara o evento SaidaRegistrada.
public abstract class Veiculo : IMonitoravel
{
    private readonly string _placa;
    private readonly DateTime _horarioEntrada;
    private readonly string _tipo;
    private DateTime? _horarioSaida;
    private double _valorPago;

    // Construtor protected: só as subclasses chamam, via base(...).
    protected Veiculo(string placa, DateTime horarioEntrada, string tipo)
    {
        _placa = placa.Trim().ToUpper();
        _horarioEntrada = horarioEntrada;
        _tipo = tipo;
    }

    public string Placa => _placa;
    public DateTime HorarioEntrada => _horarioEntrada;
    public string Tipo => _tipo;
    public DateTime? HorarioSaida => _horarioSaida;
    public bool SaiuDoEstacionamento => _horarioSaida.HasValue;

    // Mesma regra do TP2: o valor pago nunca fica negativo.
    public double ValorPago
    {
        get { return _valorPago; }
        private set
        {
            if (value >= 0)
            {
                _valorPago = value;
            }
        }
    }

    // Nome do perfil de cobrança, definido por cada subclasse.
    public abstract string Perfil { get; }

    // Tempo de permanência em minutos. Se o veículo ainda não saiu,
    // conta até o momento atual.
    public int MinutosPermanencia
    {
        get
        {
            DateTime fim = _horarioSaida ?? DateTime.Now;
            int minutos = (int)(fim - _horarioEntrada).TotalMinutes;
            return minutos < 0 ? 0 : minutos;
        }
    }

    // Exercício 6 - Evento disparado depois que a saída é registrada e o valor calculado.
    // Veiculo não sabe quem está ouvindo (portaria, painel de faturamento, log...).
    public event Action<Veiculo>? SaidaRegistrada;

    // Exercício 2 - Cada perfil tem sua própria fórmula (override nas subclasses).
    public abstract double CalcularValorPago();

    // Exercício 6 - Registra a saída, calcula o valor final e avisa os interessados.
    public void RegistrarSaida(DateTime horarioSaida)
    {
        if (horarioSaida < _horarioEntrada)
        {
            throw new ArgumentException("O horário de saída não pode ser anterior ao horário de entrada.", nameof(horarioSaida));
        }

        _horarioSaida = horarioSaida;
        ValorPago = CalcularValorPago();

        // ?.Invoke: só dispara se houver pelo menos um inscrito.
        SaidaRegistrada?.Invoke(this);
    }

    // Exercício 4 - Status coerente com os dados do veículo.
    public virtual string ObterStatus()
    {
        if (SaiuDoEstacionamento)
        {
            return $"Veículo {Placa} ({Perfil}, {Tipo}) saiu às {_horarioSaida:HH:mm} após {MinutosPermanencia} min - pagou R$ {ValorPago:F2}";
        }

        return $"Veículo {Placa} ({Perfil}, {Tipo}) no pátio desde {HorarioEntrada:HH:mm}";
    }

    public override string ToString()
    {
        return $"{Placa,-8} | {Perfil,-11} | {Tipo,-6} | {MinutosPermanencia,4} min | R$ {CalcularValorPago(),7:F2}";
    }
}
