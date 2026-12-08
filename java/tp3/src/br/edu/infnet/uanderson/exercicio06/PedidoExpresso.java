package br.edu.infnet.uanderson.exercicio06;

import br.edu.infnet.uanderson.comum.Endereco;
import br.edu.infnet.uanderson.exercicio03.Pedido;

import java.util.List;

/*
 * Exercício 6 - PedidoExpresso com rastreamento por composição.
 */
public class PedidoExpresso extends Pedido implements Rastreavel {

    private final double taxaUrgencia;
    private final HistoricoRastreamento historico;

    public PedidoExpresso(String codigo, double peso, Endereco endereco, double taxaUrgencia) {
        super(codigo, peso, endereco);
        if (taxaUrgencia < 0) {
            throw new IllegalArgumentException("A taxa de urgência não pode ser negativa: " + taxaUrgencia);
        }
        this.taxaUrgencia = taxaUrgencia;
        this.historico = new HistoricoRastreamento("Pedido expresso registrado - coleta prioritária");
    }

    public double getTaxaUrgencia() {
        return taxaUrgencia;
    }

    public void registrarEvento(String descricao) {
        historico.registrar(descricao);
    }

    @Override
    public double calcularCustoTotal() {
        return calcularCustoBase() + taxaUrgencia;
    }

    @Override
    public String statusAtual() {
        return "Pedido EXPRESSO " + getCodigo() + " -> " + historico.statusAtual()
                + " (" + historico.quantidadeEventos() + " evento(s), prazo de 24 horas)";
    }

    @Override
    public List<EventoRastreamento> historico() {
        return historico.getEventos();
    }

    @Override
    public String getDescricaoCompleta() {
        return super.getDescricaoCompleta()
                + String.format(PT_BR, " | Expresso (taxa de urgência: R$ %.2f)", taxaUrgencia);
    }
}
