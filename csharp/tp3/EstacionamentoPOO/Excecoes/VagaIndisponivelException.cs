namespace EstacionamentoPOO.Excecoes;

// Exercício 8 - Exceção lançada ao tentar ocupar uma vaga que já está ocupada.
public class VagaIndisponivelException : Exception
{
    public VagaIndisponivelException()
    {
    }

    public VagaIndisponivelException(string mensagem) : base(mensagem)
    {
    }

    public VagaIndisponivelException(string mensagem, Exception excecaoInterna) : base(mensagem, excecaoInterna)
    {
    }

    public VagaIndisponivelException(int numeroVaga, string placaOcupante)
        : base($"A vaga {numeroVaga} já está ocupada pelo veículo {placaOcupante}.")
    {
        NumeroVaga = numeroVaga;
        PlacaOcupante = placaOcupante;
    }

    public int NumeroVaga { get; }
    public string PlacaOcupante { get; } = string.Empty;
}
