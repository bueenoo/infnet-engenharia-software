package br.edu.infnet.uanderson.exercicio01;

import br.edu.infnet.uanderson.comum.Endereco;

/*
 * Exercício 1 - Pedido com entrega expressa.
 *
 * PedidoExpresso "é um" Pedido (herança): recebe código, peso e endereço da
 * superclasse e acrescenta apenas o que é específico da entrega expressa,
 * a taxa de urgência.
 */
public class PedidoExpresso extends Pedido {

    private final double taxaUrgencia;

    public PedidoExpresso(String codigo, double peso, Endereco endereco, double taxaUrgencia) {
        // super(...) precisa ser a primeira instrução: inicializa (e valida)
        // os atributos herdados antes de qualquer coisa da subclasse.
        super(codigo, peso, endereco);

        if (taxaUrgencia < 0) {
            throw new IllegalArgumentException("A taxa de urgência não pode ser negativa: " + taxaUrgencia);
        }
        this.taxaUrgencia = taxaUrgencia;
    }

    public double getTaxaUrgencia() {
        return taxaUrgencia;
    }

    /** Custo total = peso convertido em custo (regra herdada) + taxa de urgência. */
    public double calcularCustoTotal() {
        return calcularCustoBase() + taxaUrgencia;
    }

    @Override
    public String getDescricaoCompleta() {
        return super.getDescricaoCompleta()
                + String.format(PT_BR, " | Expresso (taxa de urgência: R$ %.2f)", taxaUrgencia);
    }
}
