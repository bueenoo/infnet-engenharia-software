package br.edu.infnet.uanderson.exercicio09;

/*
 * Exercício 9 - Painel de volume de pedidos por dia da semana.
 *
 *  - totaisPorDia[7]      : array unidimensional, total de pedidos de cada dia;
 *  - pedidosPorTipo[7][2] : array bidimensional, uma linha por dia e uma coluna
 *                           por tipo (coluna 0 = padrão, coluna 1 = expresso).
 *
 * Regra de consistência: para cada dia d,
 *     pedidosPorTipo[d][PADRAO] + pedidosPorTipo[d][EXPRESSO] == totaisPorDia[d]
 */
public class PainelSemanal {

    private static final String[] DIAS = {"Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado", "Domingo"};
    private static final int PADRAO = 0;
    private static final int EXPRESSO = 1;

    public static void main(String[] args) {
        // Passo 1: total de pedidos por dia (valores fictícios)
        int[] totaisPorDia = {120, 135, 128, 150, 210, 95, 40};

        // Passo 2: pedidos por tipo; cada linha soma o total do dia correspondente
        int[][] pedidosPorTipo = {
                {90, 30},   // Segunda  = 120
                {100, 35},  // Terça    = 135
                {98, 30},   // Quarta   = 128
                {105, 45},  // Quinta   = 150
                {140, 70},  // Sexta    = 210
                {70, 25},   // Sábado   = 95
                {32, 8}     // Domingo  = 40
        };

        System.out.println("=== TESTE 1: DADOS CONSISTENTES ===");
        imprimirResumo(totaisPorDia, pedidosPorTipo);

        // Teste com valor intencionalmente inconsistente: cópia dos dados com dois erros
        int[][] dadosComErro = copiar(pedidosPorTipo);
        dadosComErro[2][EXPRESSO] = 45; // Quarta: 98 + 45 = 143, mas o total esperado é 128
        dadosComErro[6][PADRAO] = 30;   // Domingo: 30 + 8 = 38, mas o total esperado é 40

        System.out.println("\n=== TESTE 2: DADOS COM VALORES INTENCIONALMENTE INCONSISTENTES ===");
        imprimirResumo(totaisPorDia, dadosComErro);
    }

    /** Imprime o resumo por dia e devolve quantos dias estão inconsistentes. */
    public static int imprimirResumo(int[] totaisPorDia, int[][] pedidosPorTipo) {
        if (totaisPorDia.length != DIAS.length || pedidosPorTipo.length != DIAS.length) {
            throw new IllegalArgumentException("Os arrays devem ter exatamente 7 posições (uma por dia).");
        }

        System.out.printf("%-8s | %6s | %8s | %10s | %11s | %s%n",
                "Dia", "Padrão", "Expresso", "Soma tipos", "Total (1D)", "Situação");
        System.out.println("-".repeat(70));

        int inconsistencias = 0;
        int somaSemana = 0;
        int diaPico = 0;

        for (int d = 0; d < pedidosPorTipo.length; d++) {
            int somaColunas = 0;
            for (int t = 0; t < pedidosPorTipo[d].length; t++) {
                somaColunas += pedidosPorTipo[d][t];
            }

            boolean confere = somaColunas == totaisPorDia[d];
            String situacao;
            if (confere) {
                situacao = "OK";
            } else {
                inconsistencias++;
                situacao = String.format("INCONSISTENTE (diferença de %+d)", somaColunas - totaisPorDia[d]);
            }

            System.out.printf("%-8s | %6d | %8d | %10d | %11d | %s%n",
                    DIAS[d], pedidosPorTipo[d][PADRAO], pedidosPorTipo[d][EXPRESSO],
                    somaColunas, totaisPorDia[d], situacao);

            somaSemana += totaisPorDia[d];
            if (totaisPorDia[d] > totaisPorDia[diaPico]) {
                diaPico = d;
            }
        }

        System.out.println("-".repeat(70));
        System.out.printf("Total da semana: %d pedidos | Média diária: %.1f | Pico de demanda: %s (%d pedidos)%n",
                somaSemana, somaSemana / (double) totaisPorDia.length, DIAS[diaPico], totaisPorDia[diaPico]);

        if (inconsistencias == 0) {
            System.out.println("Verificação: todos os dias conferem com o total esperado.");
        } else {
            System.out.println("Verificação: ATENÇÃO, " + inconsistencias
                    + " dia(s) com soma por tipo diferente do total esperado.");
        }
        return inconsistencias;
    }

    /** Cópia profunda: copia cada linha, para que alterar a cópia não altere o original. */
    private static int[][] copiar(int[][] original) {
        int[][] copia = new int[original.length][];
        for (int i = 0; i < original.length; i++) {
            copia[i] = original[i].clone();
        }
        return copia;
    }
}
