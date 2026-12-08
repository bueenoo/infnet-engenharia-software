package br.edu.infnet.uanderson.exercicio05;

import br.edu.infnet.uanderson.comum.Endereco;
import br.edu.infnet.uanderson.exercicio03.Pedido;

/*
 * Exercício 5 - PedidoExpresso rastreável.
 */
public class PedidoExpresso extends Pedido implements Rastreavel {

    private final double taxaUrgencia;
    private String etapa;

    public PedidoExpresso(String codigo, double peso, Endereco endereco, double taxaUrgencia) {
        super(codigo, peso, endereco);
        if (taxaUrgencia < 0) {
            throw new IllegalArgumentException("A taxa de urgência não pode ser negativa: " + taxaUrgencia);
        }
        this.taxaUrgencia = taxaUrgencia;
        this.etapa = "Aguardando coleta prioritária";
    }

    public double getTaxaUrgencia() {
        return taxaUrgencia;
    }

    public void atualizarEtapa(String novaEtapa) {
        if (novaEtapa == null || novaEtapa.isBlank()) {
            throw new IllegalArgumentException("A etapa do pedido não pode ser vazia.");
        }
        this.etapa = novaEtapa.trim();
    }

    @Override
    public double calcularCustoTotal() {
        return calcularCustoBase() + taxaUrgencia;
    }

    @Override
    public String statusAtual() {
        return "Pedido EXPRESSO " + getCodigo() + " -> " + etapa
                + " (destino: " + getEndereco().getCidade() + ", prazo de 24 horas)";
    }

    @Override
    public String getDescricaoCompleta() {
        return super.getDescricaoCompleta()
                + String.format(PT_BR, " | Expresso (taxa de urgência: R$ %.2f)", taxaUrgencia);
    }
}
