package br.edu.infnet.uanderson.exercicio02;

import br.edu.infnet.uanderson.comum.Endereco;

/*
 * Exercício 2 - Pedido com entrega padrão.
 *
 * Não tem atributos extras nem custos adicionais: o custo total é apenas
 * o cálculo básico por peso herdado de Pedido.
 */
public class PedidoPadrao extends Pedido {

    public PedidoPadrao(String codigo, double peso, Endereco endereco) {
        super(codigo, peso, endereco);
    }

    /** Entrega padrão: só o custo pelo peso, sem acréscimos. */
    public double calcularCustoTotal() {
        return calcularCustoBase();
    }

    @Override
    public String getDescricaoCompleta() {
        return super.getDescricaoCompleta() + " | Padrão";
    }
}
