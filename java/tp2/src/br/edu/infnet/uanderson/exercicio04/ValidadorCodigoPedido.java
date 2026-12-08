package br.edu.infnet.uanderson.exercicio04;

/*
 * Exercício 4 - Lógica de normalização e validação extraída para uma classe
 * própria, com métodos public static, para que qualquer parte do sistema
 * possa reutilizá-la sem duplicar código e sem precisar criar objetos.
 *
 * O construtor é privado porque esta é uma classe utilitária: ela só
 * agrupa operações e não faz sentido instanciá-la.
 */
public class ValidadorCodigoPedido {

    private static final int TAMANHO_CODIGO = 7;
    private static final int QUANTIDADE_LETRAS = 3;

    private ValidadorCodigoPedido() {
    }

    /** Remove espaços das extremidades e converte as letras para maiúsculas. */
    public static String normalizarCodigo(String codigo) {
        if (codigo == null) {
            return "";
        }
        return codigo.trim().toUpperCase();
    }

    /** Devolve true se o código normalizado seguir o padrão AAA0000. */
    public static boolean codigoValido(String codigoNormalizado) {
        if (codigoNormalizado == null || codigoNormalizado.length() != TAMANHO_CODIGO) {
            return false;
        }

        for (int i = 0; i < TAMANHO_CODIGO; i++) {
            char c = codigoNormalizado.charAt(i);
            boolean posicaoDeLetra = i < QUANTIDADE_LETRAS;

            if (posicaoDeLetra && !letraMaiusculaAZ(c)) {
                return false;
            }
            if (!posicaoDeLetra && !digitoZeroANove(c)) {
                return false;
            }
        }
        return true;
    }

    private static boolean letraMaiusculaAZ(char c) {
        return Character.isLetter(c) && c >= 'A' && c <= 'Z';
    }

    private static boolean digitoZeroANove(char c) {
        return Character.isDigit(c) && c >= '0' && c <= '9';
    }
}
