package br.edu.infnet.uanderson.exercicio02;

import br.edu.infnet.uanderson.comum.Endereco;

import java.util.Locale;

/*
 * Exercício 2 - Pedido passa a ser ABSTRATO.
 *
 * Todo pedido real é padrão ou expresso, então não faz sentido existir um
 * "Pedido" sem tipo de entrega. Com "abstract", o compilador impede
 * "new Pedido(...)": a classe só serve de base para PedidoPadrao e
 * PedidoExpresso, que formam a hierarquia abaixo dela.
 *
 *                 Pedido (abstract)
 *                /                 \
 *        PedidoPadrao         PedidoExpresso
 *
 * O construtor continua existindo (e é protected): ele não cria um Pedido
 * "solto", apenas inicializa a parte herdada quando a subclasse chama super(...).
 */
public abstract class Pedido {

    public static final double CUSTO_POR_KG = 5.00;

    protected static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private final String codigo;
    private final double peso;
    private final Endereco endereco;

    protected Pedido(String codigo, double peso, Endereco endereco) {
        if (peso <= 0 || Double.isNaN(peso) || Double.isInfinite(peso)) {
            throw new IllegalArgumentException("Peso inválido para o pedido " + codigo + ": " + peso);
        }
        if (endereco == null) {
            throw new IllegalArgumentException("O endereço do pedido " + codigo + " é obrigatório.");
        }
        this.codigo = codigo;
        this.peso = peso;
        this.endereco = endereco;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPeso() {
        return peso;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    /** Peso convertido em custo: peso x valor fixo por quilo. */
    public double calcularCustoBase() {
        return peso * CUSTO_POR_KG;
    }

    public String getDescricaoCompleta() {
        return String.format(PT_BR, "Pedido %s | Peso: %6.2f kg | Destino: %s",
                codigo, peso, endereco.getEnderecoFormatado());
    }

    @Override
    public String toString() {
        return getDescricaoCompleta();
    }
}
