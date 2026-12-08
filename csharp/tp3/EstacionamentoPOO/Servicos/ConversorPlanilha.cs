namespace EstacionamentoPOO.Servicos;

// Exercício 9 - Conversão dos minutos digitados na planilha usando o padrão TryXxx.
public static class ConversorPlanilha
{
    // Retorna true/false e entrega o valor pelo parâmetro out, sem lançar exceção.
    // Também rejeita minutos negativos, que não fazem sentido como permanência.
    public static bool TentarConverterMinutos(string? texto, out int minutos)
    {
        minutos = 0;

        if (string.IsNullOrWhiteSpace(texto))
        {
            return false;
        }

        if (!int.TryParse(texto.Trim(), out int convertido) || convertido < 0)
        {
            return false;
        }

        minutos = convertido;
        return true;
    }
}
