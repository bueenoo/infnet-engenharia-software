package br.edu.infnet.uanderson.exercicio06;

import java.util.List;

/*
 * Exercício 6 - Devolução com rastreamento por composição.
 *
 * Não estende Pedido (não é um pedido), mas reaproveita exatamente o mesmo
 * HistoricoRastreamento usado pelos pedidos. É aqui que a composição mostra
 * sua vantagem: o comportamento de rastreamento é compartilhado sem exigir
 * uma superclasse comum.
 */
public class Devolucao implements Rastreavel {

    private final String codigo;
    private final String codigoPedidoOriginal;
    private final String motivo;
    private final HistoricoRastreamento historico;

    public Devolucao(String codigo, String codigoPedidoOriginal, String motivo) {
        if (codigo == null || codigo.isBlank() || codigoPedidoOriginal == null || codigoPedidoOriginal.isBlank()) {
            throw new IllegalArgumentException("Código da devolução e do pedido original são obrigatórios.");
        }
        this.codigo = codigo;
        this.codigoPedidoOriginal = codigoPedidoOriginal;
        this.motivo = (motivo == null || motivo.isBlank()) ? "não informado" : motivo.trim();
        this.historico = new HistoricoRastreamento("Devolução solicitada pelo cliente");
    }

    public String getCodigo() {
        return codigo;
    }

    public String getCodigoPedidoOriginal() {
        return codigoPedidoOriginal;
    }

    public String getMotivo() {
        return motivo;
    }

    public void registrarEvento(String descricao) {
        historico.registrar(descricao);
    }

    @Override
    public String statusAtual() {
        return "Devolução " + codigo + " (pedido " + codigoPedidoOriginal + ", motivo: " + motivo + ") -> "
                + historico.statusAtual() + " (" + historico.quantidadeEventos() + " evento(s))";
    }

    @Override
    public List<EventoRastreamento> historico() {
        return historico.getEventos();
    }
}
