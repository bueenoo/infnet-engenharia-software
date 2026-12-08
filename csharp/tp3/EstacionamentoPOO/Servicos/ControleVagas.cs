using EstacionamentoPOO.Entidades;
using EstacionamentoPOO.Excecoes;

namespace EstacionamentoPOO.Servicos;

// Exercício 8 - Controla quais vagas estão ocupadas e por qual veículo.
public class ControleVagas
{
    // Chave: número da vaga. Valor: veículo que está nela.
    private readonly Dictionary<int, Veiculo> _vagasOcupadas = new();

    public int TotalOcupadas => _vagasOcupadas.Count;

    public void RegistrarEntrada(Veiculo veiculo, int numeroVaga)
    {
        if (_vagasOcupadas.TryGetValue(numeroVaga, out Veiculo? ocupante))
        {
            // Em vez de sobrescrever o registro anterior em silêncio, gera um erro claro.
            throw new VagaIndisponivelException(numeroVaga, ocupante.Placa);
        }

        _vagasOcupadas[numeroVaga] = veiculo;
        Console.WriteLine($"Entrada registrada: {veiculo.Placa} na vaga {numeroVaga}.");
    }

    public void LiberarVaga(int numeroVaga)
    {
        _vagasOcupadas.Remove(numeroVaga);
    }
}
