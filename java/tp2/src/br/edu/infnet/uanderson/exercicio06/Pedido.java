package br.edu.infnet.uanderson.exercicio06;

/*
 * Exercício 6 - Pedido como entidade própria.
 *
 * Os atributos são privados e só podem ser lidos pelos getters, de modo
 * que nenhum código de fora da classe acessa os dados diretamente.
 */
public class Pedido {

    /** Destino usado quando o operador não informa um: o centro de distribuição principal. */
    public static final String DESTINO_PADRAO = "Centro de Distribuição - Rio de Janeiro/RJ";

    private String codigo;
    private double peso;
    private String destino;

    /** Construtor completo: recebe código, peso e destino. */
    public Pedido(String codigo, double peso, String destino) {
        this.codigo = codigo;
        this.peso = peso;
        this.destino = destino;
    }

    /** Construtor reduzido: recebe código e peso e usa o destino padrão. */
    public Pedido(String codigo, double peso) {
        this(codigo, peso, DESTINO_PADRAO); // reaproveita o construtor completo
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPeso() {
        return peso;
    }

    public String getDestino() {
        return destino;
    }
}
