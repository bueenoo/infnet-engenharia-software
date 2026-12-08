package br.edu.infnet.uanderson.exercicio10;

/*
 * Exercício 10 - Painel com composição (Pedido + Endereco) e contador estático.
 */
public class PainelPedidos {

    public static void main(String[] args) {
        System.out.println("=== PAINEL DE PEDIDOS ===");
        System.out.println("Pedidos criados ao iniciar: " + Pedido.getTotalPedidosCriados() + "\n");

        Pedido[] pedidos = {
                new Pedido("ABC1234", 12.5, new Endereco("Rua da Conceição", "45", "Niterói", "RJ")),
                new Pedido("XYZ9876", 60.0, new Endereco("Av. Paulista", "1578", "São Paulo", "SP")),
                new Pedido("RJX0001", 4.3, new Endereco("Rua da Bahia", "1148", "Belo Horizonte", "MG")),
                new Pedido("SPZ4321", 25.75, new Endereco("Rua XV de Novembro", "Curitiba"))
        };

        for (Pedido pedido : pedidos) {
            System.out.println(pedido.getDescricaoCompleta());
        }

        // Tentativa de criar um pedido inválido: não deve entrar na contagem
        try {
            new Pedido("ERR0001", -1.0, new Endereco("Rua Teste", "Rio de Janeiro"));
        } catch (IllegalArgumentException e) {
            System.out.println("\nPedido recusado (não contabilizado): " + e.getMessage());
        }

        // Atributo estático lido pela CLASSE, não por uma instância
        System.out.println("\nTotal de pedidos criados pelo sistema: " + Pedido.getTotalPedidosCriados());
    }
}
