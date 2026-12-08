package br.edu.infnet.uanderson.exercicio09;

/*
 * Exercício 9 - Registro imutável do despacho.
 *
 * Um record gera automaticamente: campos private final, construtor,
 * métodos de acesso (codigoPedido() e prioridadeFinal()), equals, hashCode
 * e toString. Não existem setters, então o registro não muda depois de criado.
 *
 * O construtor compacto valida os dados, impedindo um despacho sem código
 * ou sem prioridade.
 */
public record DespachoPedido(String codigoPedido, Prioridade prioridadeFinal) {

    public DespachoPedido {
        if (codigoPedido == null || codigoPedido.isBlank()) {
            throw new IllegalArgumentException("O código do pedido despachado é obrigatório.");
        }
        if (prioridadeFinal == null) {
            throw new IllegalArgumentException("A prioridade final do despacho é obrigatória.");
        }
    }

    /** Cria o registro de despacho a partir do estado atual de um Pedido. */
    public static DespachoPedido de(Pedido pedido) {
        return new DespachoPedido(pedido.getCodigo(), pedido.getPrioridade());
    }
}
