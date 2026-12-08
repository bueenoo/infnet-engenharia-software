using EstacionamentoPOO.Interfaces;

namespace EstacionamentoPOO.Entidades;

// Exercício 4 - Reserva de vaga feita com antecedência.
// NÃO é um Veiculo (o carro ainda não chegou), mas também é monitorável.
public class Reserva : IMonitoravel
{
    private readonly string _placaPrevista;
    private readonly DateTime _chegadaPrevista;
    private readonly PosicaoVaga _vaga;

    public Reserva(string placaPrevista, DateTime chegadaPrevista, PosicaoVaga vaga)
    {
        _placaPrevista = placaPrevista.Trim().ToUpper();
        _chegadaPrevista = chegadaPrevista;
        _vaga = vaga;
    }

    public string PlacaPrevista => _placaPrevista;
    public DateTime ChegadaPrevista => _chegadaPrevista;
    public PosicaoVaga Vaga => _vaga;

    public string ObterStatus()
    {
        return $"Reserva para {PlacaPrevista} - {Vaga} - chegada prevista em {ChegadaPrevista:dd/MM HH:mm}";
    }
}
