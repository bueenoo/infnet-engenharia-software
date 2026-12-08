using EstacionamentoPOO.Entidades;

namespace EstacionamentoPOO.Servicos;

// Exercício 6 - Ouvinte do evento SaidaRegistrada.
// Veiculo não conhece a Portaria: é a Portaria que se inscreve no evento.
public class Portaria
{
    private readonly string _nome;

    public Portaria(string nome)
    {
        _nome = nome;
    }

    public void Monitorar(params Veiculo[] veiculos)
    {
        foreach (Veiculo veiculo in veiculos)
        {
            veiculo.SaidaRegistrada += AoRegistrarSaida;
        }
    }

    public void PararDeMonitorar(Veiculo veiculo)
    {
        veiculo.SaidaRegistrada -= AoRegistrarSaida;
    }

    // Assinatura compatível com Action<Veiculo>.
    private void AoRegistrarSaida(Veiculo veiculo)
    {
        Console.WriteLine($"[{_nome}] Saída registrada - placa {veiculo.Placa} | valor pago R$ {veiculo.ValorPago:F2}");
    }
}
