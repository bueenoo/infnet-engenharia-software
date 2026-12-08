package br.edu.infnet.uanderson.exercicio03;

import br.edu.infnet.uanderson.comum.Endereco;

/*
 * Exercício 3 - PedidoPadrao implementa o método abstrato da superclasse.
 */
public class PedidoPadrao extends Pedido {

    public PedidoPadrao(String codigo, double peso, Endereco endereco) {
        super(codigo, peso, endereco);
    }

    /** Entrega padrão: apenas o custo pelo peso. */
    @Override
    public double calcularCustoTotal() {
        return calcularCustoBase();
    }

    @Override
    public String getDescricaoCompleta() {
        return super.getDescricaoCompleta() + " | Padrão";
    }
}
