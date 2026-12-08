package br.edu.infnet.uanderson.exercicio05;

/*
 * Exercício 5 - Devolução de mercadoria.
 *
 * Uma devolução NÃO é um pedido (não tem custo de entrega calculado por
 * peso, não tem tipo padrão/expresso), então não faz sentido estender
 * Pedido. Mesmo assim ela precisa ser rastreada: basta implementar a
 * interface Rastreavel.
 */
public class Devolucao implements Rastreavel {

    private final String codigo;
    private final String codigoPedidoOriginal;
    private final String motivo;
    private String situacao;

    public Devolucao(String codigo, String codigoPedidoOriginal, String motivo) {
        if (codigo == null || codigo.isBlank() || codigoPedidoOriginal == null || codigoPedidoOriginal.isBlank()) {
            throw new IllegalArgumentException("Código da devolução e do pedido original são obrigatórios.");
        }
        this.codigo = codigo;
        this.codigoPedidoOriginal = codigoPedidoOriginal;
        this.motivo = (motivo == null || motivo.isBlank()) ? "não informado" : motivo.trim();
        this.situacao = "Solicitada pelo cliente";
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

    public void atualizarSituacao(String novaSituacao) {
        if (novaSituacao == null || novaSituacao.isBlank()) {
            throw new IllegalArgumentException("A situação da devolução não pode ser vazia.");
        }
        this.situacao = novaSituacao.trim();
    }

    @Override
    public String statusAtual() {
        return "Devolução " + codigo + " (pedido " + codigoPedidoOriginal + ", motivo: " + motivo + ") -> "
                + situacao;
    }
}
