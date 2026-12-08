package br.edu.infnet.uanderson.exercicio02;

/*
 * Exercício 2 - Normalização e validação do código do pedido.
 *
 * Padrão da empresa: três letras maiúsculas (A-Z) seguidas de quatro dígitos.
 * Exemplo: ABC1234. Nenhuma expressão regular é usada; a verificação é feita
 * posição a posição com Character.isLetter / Character.isDigit.
 */
public class ValidadorCodigo {

    private static final int TAMANHO_CODIGO = 7;
    private static final int QUANTIDADE_LETRAS = 3;

    public static void main(String[] args) {
        System.out.println("=== VALIDAÇÃO DE CÓDIGOS DE PEDIDO ===\n");

        // Caso 1: código já no formato correto
        String caso1 = "ABC1234";
        String normalizado1 = normalizar(caso1);
        System.out.println("Caso 1 (válido)          | entrada: [" + caso1 + "] -> normalizado: ["
                + normalizado1 + "] -> " + (validar(normalizado1) ? "VÁLIDO" : "INVÁLIDO"));

        // Caso 2: espaços extras e letras minúsculas
        String caso2 = "   xyz9876  ";
        String normalizado2 = normalizar(caso2);
        System.out.println("Caso 2 (espaços extras)  | entrada: [" + caso2 + "] -> normalizado: ["
                + normalizado2 + "] -> " + (validar(normalizado2) ? "VÁLIDO" : "INVÁLIDO"));

        // Caso 3: formato incorreto (duas letras e cinco dígitos)
        String caso3 = "AB12345";
        String normalizado3 = normalizar(caso3);
        System.out.println("Caso 3 (formato errado)  | entrada: [" + caso3 + "] -> normalizado: ["
                + normalizado3 + "] -> " + (validar(normalizado3) ? "VÁLIDO" : "INVÁLIDO"));

        // Caso 4 (extra): letra acentuada - isLetter aceita 'Ç', mas não está entre A e Z
        String caso4 = "açú1234";
        String normalizado4 = normalizar(caso4);
        System.out.println("Caso 4 (letra acentuada) | entrada: [" + caso4 + "] -> normalizado: ["
                + normalizado4 + "] -> " + (validar(normalizado4) ? "VÁLIDO" : "INVÁLIDO"));
    }

    /** Remove espaços das extremidades e converte as letras para maiúsculas. */
    public static String normalizar(String codigo) {
        if (codigo == null) {
            return "";
        }
        return codigo.trim().toUpperCase();
    }

    /** Verifica se o código (já normalizado) segue o padrão AAA0000. */
    public static boolean validar(String codigo) {
        if (codigo == null || codigo.length() != TAMANHO_CODIGO) {
            return false;
        }

        for (int i = 0; i < TAMANHO_CODIGO; i++) {
            char c = codigo.charAt(i);

            if (i < QUANTIDADE_LETRAS) {
                // isLetter aceita letras de qualquer alfabeto (Ç, É, ...);
                // por isso também é exigido o intervalo 'A'..'Z'.
                if (!Character.isLetter(c) || c < 'A' || c > 'Z') {
                    return false;
                }
            } else {
                // isDigit também aceita dígitos de outros alfabetos;
                // o intervalo '0'..'9' garante apenas algarismos arábicos comuns.
                if (!Character.isDigit(c) || c < '0' || c > '9') {
                    return false;
                }
            }
        }
        return true;
    }
}
