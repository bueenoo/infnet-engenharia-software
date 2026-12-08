package br.edu.infnet.uanderson.exercicio03;

import java.util.Locale;

/*
 * Exercício 3 - Resumo diário formatado.
 *
 * %5d  -> total de pedidos alinhado à direita em um campo de 5 caracteres.
 * %.2f -> peso médio com exatamente duas casas decimais.
 *
 * O Locale pt-BR é informado explicitamente para que o separador decimal
 * seja sempre a vírgula, independentemente da configuração da máquina.
 */
public class ResumoDiario {

    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    public static void main(String[] args) {
        System.out.println("=== RESUMO DIÁRIO DE PEDIDOS ===\n");

        imprimirResumo("10/11/2026", 3, 4.5);          // dia com poucos pedidos
        imprimirResumo("11/11/2026", 1250, 23.456789);  // dia com muitos pedidos
        imprimirResumo("12/11/2026", 87, 10.0);         // dia intermediário
        imprimirResumo("13/11/2026", 42, 7.0 / 3.0);    // dízima periódica (2,333...)
    }

    /** Imprime uma linha de resumo com o total de pedidos e o peso médio. */
    public static void imprimirResumo(String data, int totalPedidos, double pesoMedio) {
        String linha = String.format(PT_BR,
                "Dia %s | Pedidos processados: %5d | Peso médio: %.2f kg",
                data, totalPedidos, pesoMedio);
        System.out.println(linha);
    }
}
