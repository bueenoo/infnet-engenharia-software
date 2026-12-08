package br.edu.infnet.uanderson.exercicio03;

import br.edu.infnet.uanderson.comum.Endereco;

/*
 * Exercício 3 - PedidoExpresso já tinha calcularCustoTotal() desde o
 * Exercício 1, com a mesma assinatura do método abstrato
 * (public double calcularCustoTotal(), sem parâmetros). Por isso nenhuma
 * mudança de assinatura foi necessária: apenas foi incluído @Override, que
 * faz o compilador confirmar que o método realmente cumpre o contrato de Pedido.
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

    /** Entrega expressa: custo pelo peso + taxa de urgência. */
    @Override
    public double calcularCustoTotal() {
        return calcularCustoBase() + taxaUrgencia;
    }

    @Override
    public String getDescricaoCompleta() {
        return super.getDescricaoCompleta()
                + String.format(PT_BR, " | Expresso (taxa de urgência: R$ %.2f)", taxaUrgencia);
    }
}
