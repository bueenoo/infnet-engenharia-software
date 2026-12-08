using EstacionamentoPOO.Entidades;

namespace EstacionamentoPOO.Servicos;

// Exercício 7 - Filtro genérico: o critério chega pronto como Func<Veiculo, bool>.
// Para mudar o critério basta passar outra lambda, sem criar um método novo.
public static class FiltroVeiculos
{
    public static List<Veiculo> Filtrar(List<Veiculo> veiculos, Func<Veiculo, bool> criterio)
    {
        List<Veiculo> selecionados = new List<Veiculo>();

        foreach (Veiculo veiculo in veiculos)
        {
            if (criterio(veiculo))
            {
                selecionados.Add(veiculo);
            }
        }

        return selecionados;
    }
}
