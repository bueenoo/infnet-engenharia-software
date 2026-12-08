package br.edu.infnet.uanderson.exercicio02;

import br.edu.infnet.uanderson.comum.Endereco;

/*
 * Exercício 2 - PedidoExpresso, agora irmão de PedidoPadrao na hierarquia
 * que tem o Pedido abstrato no topo.
 *
 * Nada muda no código em relação ao Exercício 1: ele já estendia Pedido e já
 * chamava super(...). A diferença é que a superclasse agora é abstrata e
 * existe uma segunda subclasse (PedidoPadrao) ao lado dele.
 */
public class PedidoExpresso extends Pedido {

    private final double taxaUrgencia;

    public PedidoExpresso(String codigo, double peso, Endereco endereco, double taxaUrgencia) {
        super(codigo, peso, endereco);
        if (taxaUrgencia < 0) {
            throw new IllegalArgumentException("A taxa de urgência não pode ser negativa: " + taxaUrgencia);
        }
        this.taxaUrgencia = taxaUrgencia;
    }

    public double getTaxaUrgencia() {
        return taxaUrgencia;
    }

    public double calcularCustoTotal() {
        return calcularCustoBase() + taxaUrgencia;
    }

    @Override
    public String getDescricaoCompleta() {
        return super.getDescricaoCompleta()
                + String.format(PT_BR, " | Expresso (taxa de urgência: R$ %.2f)", taxaUrgencia);
    }
}
