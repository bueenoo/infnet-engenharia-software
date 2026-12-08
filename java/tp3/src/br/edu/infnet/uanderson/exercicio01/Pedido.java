package br.edu.infnet.uanderson.exercicio01;

import br.edu.infnet.uanderson.comum.Endereco;

import java.util.Locale;

/*
 * Exercício 1 - Pedido "comum" (ainda uma classe concreta).
 *
 * É a evolução do Pedido do TP2: código, peso e Endereco (composição).
 * Os atributos são private; as subclasses acessam os dados pelos getters.
 *
 * O custo básico de qualquer pedido é calculado aqui, a partir do peso:
 *     custo base = peso x CUSTO_POR_KG
 * Assim a fórmula fica em um único lugar e as subclasses a reaproveitam.
 */
public class Pedido {

    /** Valor fixo cobrado por quilo transportado (R$). */
    public static final double CUSTO_POR_KG = 5.00;

    protected static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private final String codigo;
    private final double peso;
    private final Endereco endereco;

    public Pedido(String codigo, double peso, Endereco endereco) {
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
