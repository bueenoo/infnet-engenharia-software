namespace EstacionamentoPOO.Entidades;

// Exercício 11 - Posição de uma vaga (andar + número).
// struct (tipo de valor): é um dado pequeno, sem identidade própria, que não muda depois
// de criado. Como variável local fica na stack e, dentro de um objeto, fica embutido nele,
// sem alocação separada no heap e sem trabalho extra para o garbage collector.
public readonly struct PosicaoVaga
{
    public PosicaoVaga(int andar, int numero)
    {
        Andar = andar;
        Numero = numero;
    }

    public int Andar { get; }
    public int Numero { get; }

    public override string ToString() => $"Andar {Andar}, vaga {Numero:D2}";
}
