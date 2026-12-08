package br.edu.infnet.uanderson.exercicio04;

/*
 * Exercício 4 - Programa do Exercício 2 reescrito.
 *
 * O main não contém mais nenhuma regra de validação: ele apenas chama
 * ValidadorCodigoPedido.normalizarCodigo e ValidadorCodigoPedido.codigoValido.
 * Os mesmos casos de teste do Exercício 2 são usados para confirmar que o
 * comportamento permaneceu igual.
 */
public class ProgramaValidacao {

    public static void main(String[] args) {
        System.out.println("=== VALIDAÇÃO DE CÓDIGOS (lógica extraída) ===\n");

        testar("Caso 1 (válido)         ", "ABC1234");
        testar("Caso 2 (espaços extras) ", "   xyz9876  ");
        testar("Caso 3 (formato errado) ", "AB12345");
        testar("Caso 4 (letra acentuada)", "açú1234");
    }

    private static void testar(String descricao, String entrada) {
        String normalizado = ValidadorCodigoPedido.normalizarCodigo(entrada);
        boolean valido = ValidadorCodigoPedido.codigoValido(normalizado);

        System.out.println(descricao + " | entrada: [" + entrada + "] -> normalizado: ["
                + normalizado + "] -> " + (valido ? "VÁLIDO" : "INVÁLIDO"));
    }
}
