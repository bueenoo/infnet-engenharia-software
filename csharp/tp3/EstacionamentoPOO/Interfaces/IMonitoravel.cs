namespace EstacionamentoPOO.Interfaces;

// Exercício 4 - Contrato para qualquer entidade "monitorável" do sistema.
// O painel de monitoramento só precisa saber que o objeto tem ObterStatus(),
// sem conhecer a classe concreta nem a implementação interna.
public interface IMonitoravel
{
    string ObterStatus();
}
