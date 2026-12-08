package br.edu.infnet.uanderson.exercicio01;

import br.edu.infnet.uanderson.comum.Endereco;

/*
 * Exercício 1 - Demonstração de PedidoExpresso (herança + super).
 */
public class Exercicio01 {

    public static void main(String[] args) {
        PedidoExpresso expresso1 = new PedidoExpresso("EXP0001", 12.5,
                new Endereco("Rua da Conceição", "45", "Niterói", "RJ"), 30.00);
        PedidoExpresso expresso2 = new PedidoExpresso("EXP0002", 3.2,
                new Endereco("Av. Paulista", "1578", "São Paulo", "SP"), 45.50);

        System.out.println("=== PEDIDOS EXPRESSOS ===");
        System.out.printf("Fórmula: (peso x R$ %.2f/kg) + taxa de urgência%n%n", Pedido.CUSTO_POR_KG);

        PedidoExpresso[] pedidos = {expresso1, expresso2};
        for (PedidoExpresso p : pedidos) {
            System.out.println(p.getDescricaoCompleta());
            System.out.printf("  Custo pelo peso: R$ %8.2f%n", p.calcularCustoBase());
            System.out.printf("  Taxa urgência  : R$ %8.2f%n", p.getTaxaUrgencia());
            System.out.printf("  Custo total    : R$ %8.2f%n%n", p.calcularCustoTotal());
        }

        // Métodos herdados de Pedido funcionam normalmente no objeto da subclasse
        System.out.println("Código (herdado): " + expresso1.getCodigo()
                + " | Cidade (herdado): " + expresso1.getEndereco().getCidade());
    }
}
