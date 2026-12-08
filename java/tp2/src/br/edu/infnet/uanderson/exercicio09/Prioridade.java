package br.edu.infnet.uanderson.exercicio09;

/*
 * Exercício 9 - Níveis de prioridade como enum.
 *
 * Com um enum, só existem três valores possíveis e o compilador recusa
 * qualquer erro de digitação (Prioridade.URGNETE nem compila), algo que
 * não acontece com Strings soltas como "urgente".
 *
 * Cada constante guarda uma descrição legível e o método porPeso concentra
 * a regra de classificação criada no TP1 (acima de 50 kg = urgente,
 * de 10 a 50 kg = padrão, abaixo de 10 kg = leve).
 */
public enum Prioridade {

    URGENTE("Urgente"),
    PADRAO("Padrão"),
    LEVE("Leve");

    private static final double LIMITE_URGENTE = 50.0;
    private static final double LIMITE_PADRAO = 10.0;

    private final String descricao;

    Prioridade(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    /** Sugere a prioridade de acordo com o peso do pedido (regra do TP1). */
    public static Prioridade porPeso(double peso) {
        if (peso > LIMITE_URGENTE) {
            return URGENTE;
        }
        if (peso >= LIMITE_PADRAO) {
            return PADRAO;
        }
        return LEVE;
    }
}
