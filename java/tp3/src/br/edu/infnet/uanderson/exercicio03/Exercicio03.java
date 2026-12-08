package br.edu.infnet.uanderson.exercicio03;

import br.edu.infnet.uanderson.comum.Endereco;

/*
 * Exercício 3 - Ambas as subclasses seguem o mesmo contrato abstrato.
 */
public class Exercicio03 {

    public static void main(String[] args) {
        PedidoPadrao padrao = new PedidoPadrao("PAD0001", 8.0,
                new Endereco("Rua da Bahia", "1148", "Belo Horizonte", "MG"));
        PedidoExpresso expresso = new PedidoExpresso("EXP0001", 8.0,
                new Endereco("Rua XV de Novembro", "300", "Curitiba", "PR"), 25.00);

        System.out.println("=== CONTRATO: public abstract double calcularCustoTotal() ===\n");
        System.out.println(padrao.getDescricaoCompleta());
        System.out.printf("  Custo total: R$ %.2f%n", padrao.calcularCustoTotal());
        System.out.println(expresso.getDescricaoCompleta());
        System.out.printf("  Custo total: R$ %.2f%n", expresso.calcularCustoTotal());

        /*
         * Exemplo do que o compilador impede (mantido comentado):
         *
         * class PedidoAgendado extends Pedido {
         *     PedidoAgendado(String c, double p, Endereco e) { super(c, p, e); }
         *     // esqueceu de implementar calcularCustoTotal()
         * }
         *
         * Erro de compilação:
         *   PedidoAgendado is not abstract and does not override abstract method
         *   calcularCustoTotal() in Pedido
         */
        System.out.println("\nUma nova subclasse que não implementar calcularCustoTotal() não compila.");
    }
}
