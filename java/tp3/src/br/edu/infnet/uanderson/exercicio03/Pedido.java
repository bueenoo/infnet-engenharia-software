package br.edu.infnet.uanderson.exercicio03;

import br.edu.infnet.uanderson.comum.Endereco;

import java.util.Locale;

/*
 * Exercício 3 - calcularCustoTotal vira um método ABSTRATO.
 *
 * Pedido declara o contrato "todo pedido sabe calcular seu custo total",
 * mas não diz COMO. Toda subclasse concreta é obrigada pelo compilador a
 * implementar o método; se uma nova subclasse esquecer, o código não compila:
 *     error: NovoPedido is not abstract and does not override abstract
 *            method calcularCustoTotal() in Pedido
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

    /** Contrato: cada tipo de pedido define a própria fórmula de custo total. */
    public abstract double calcularCustoTotal();

    public String getCodigo() {
        return codigo;
    }

    public double getPeso() {
        return peso;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    /** Parte comum a todas as fórmulas: peso convertido em custo. */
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
