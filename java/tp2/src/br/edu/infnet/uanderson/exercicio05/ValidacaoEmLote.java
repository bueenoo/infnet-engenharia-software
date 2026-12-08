package br.edu.infnet.uanderson.exercicio05;

/*
 * Exercício 5 - Teste da sobrecarga codigoValido(String[]).
 */
public class ValidacaoEmLote {

    public static void main(String[] args) {
        String[] codigos = {
                "ABC1234",     // válido
                " rjx0001 ",   // válido após normalização
                "AB-1234",     // inválido: símbolo no lugar de letra
                "QWE123",      // inválido: só 6 caracteres
                "LOG2026",     // válido
                "1234ABC",     // inválido: ordem invertida
                null           // inválido: código ausente
        };

        // Chamada da versão que recebe um array (o compilador escolhe pelo tipo do argumento)
        boolean[] resultados = ValidadorCodigoPedido.codigoValido(codigos);

        System.out.println("=== VALIDAÇÃO EM LOTE ===\n");
        for (int i = 0; i < codigos.length; i++) {
            System.out.printf("%d) %-12s -> %s%n",
                    i + 1, "[" + codigos[i] + "]", resultados[i] ? "VÁLIDO" : "INVÁLIDO");
        }

        // Chamada da versão que recebe uma única String, para comparação
        System.out.println("\nValidação individual de \"LOG2026\": "
                + ValidadorCodigoPedido.codigoValido("LOG2026"));
    }
}
