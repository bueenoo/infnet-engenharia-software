namespace EstacionamentoPOO.Servicos;

// Exercício 10 - Ocupação das vagas em uma matriz bool[andar, vaga] (true = ocupada).
public class MapaOcupacao
{
    private readonly bool[,] _vagas;

    public MapaOcupacao(bool[,] vagas)
    {
        _vagas = vagas;
    }

    public int Andares => _vagas.GetLength(0);
    public int VagasPorAndar => _vagas.GetLength(1);

    // Percorre a matriz inteira contando as vagas ocupadas.
    public int ContarOcupadas()
    {
        int total = 0;

        for (int andar = 0; andar < Andares; andar++)
        {
            for (int vaga = 0; vaga < VagasPorAndar; vaga++)
            {
                if (_vagas[andar, vaga])
                {
                    total++;
                }
            }
        }

        return total;
    }

    // Soma de uma linha da matriz (um andar).
    public int ContarOcupadasNoAndar(int andar)
    {
        int total = 0;

        for (int vaga = 0; vaga < VagasPorAndar; vaga++)
        {
            if (_vagas[andar, vaga])
            {
                total++;
            }
        }

        return total;
    }

    public void ImprimirMapa()
    {
        Console.Write("          ");
        for (int vaga = 0; vaga < VagasPorAndar; vaga++)
        {
            Console.Write($"{vaga + 1,3}");
        }
        Console.WriteLine();

        for (int andar = 0; andar < Andares; andar++)
        {
            Console.Write($"Andar {andar + 1}:  ");
            for (int vaga = 0; vaga < VagasPorAndar; vaga++)
            {
                Console.Write(_vagas[andar, vaga] ? "  X" : "  .");
            }
            Console.WriteLine($"   -> {ContarOcupadasNoAndar(andar)} ocupada(s), {VagasPorAndar - ContarOcupadasNoAndar(andar)} livre(s)");
        }
    }
}
