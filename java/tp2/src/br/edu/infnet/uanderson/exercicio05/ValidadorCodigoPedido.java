package br.edu.infnet.uanderson.exercicio05;

/*
 * Exercício 5 - Sobrecarga de codigoValido.
 *
 * codigoValido(String)   -> valida um único código
 * codigoValido(String[]) -> valida uma lista de códigos, mantendo a ordem
 *
 * É uma sobrecarga válida porque as duas versões têm o mesmo nome, mas
 * listas de parâmetros de tipos diferentes (String x String[]). O compilador
 * escolhe qual chamar pelo tipo do argumento. O tipo de retorno diferente
 * (boolean x boolean[]) não é o que distingue os métodos.
 */
public class ValidadorCodigoPedido {

    private static final int TAMANHO_CODIGO = 7;
    private static final int QUANTIDADE_LETRAS = 3;

    private ValidadorCodigoPedido() {
    }

    public static String normalizarCodigo(String codigo) {
        if (codigo == null) {
            return "";
        }
        return codigo.trim().toUpperCase();
    }

    /** Versão 1: valida um único código já normalizado. */
    public static boolean codigoValido(String codigoNormalizado) {
        if (codigoNormalizado == null || codigoNormalizado.length() != TAMANHO_CODIGO) {
            return false;
        }

        for (int i = 0; i < TAMANHO_CODIGO; i++) {
            char c = codigoNormalizado.charAt(i);
            boolean posicaoDeLetra = i < QUANTIDADE_LETRAS;

            if (posicaoDeLetra && !(Character.isLetter(c) && c >= 'A' && c <= 'Z')) {
                return false;
            }
            if (!posicaoDeLetra && !(Character.isDigit(c) && c >= '0' && c <= '9')) {
                return false;
            }
        }
        return true;
    }

    /**
     * Versão 2 (sobrecarga): valida cada código do array e devolve um array
     * de boolean na mesma ordem. Cada código é normalizado antes da validação,
     * pois uma lista costuma vir direto da digitação dos operadores.
     * A regra em si não é repetida: este método reaproveita a versão 1.
     */
    public static boolean[] codigoValido(String[] codigos) {
        if (codigos == null) {
            return new boolean[0];
        }

        boolean[] resultados = new boolean[codigos.length];
        for (int i = 0; i < codigos.length; i++) {
            resultados[i] = codigoValido(normalizarCodigo(codigos[i]));
        }
        return resultados;
    }
}
