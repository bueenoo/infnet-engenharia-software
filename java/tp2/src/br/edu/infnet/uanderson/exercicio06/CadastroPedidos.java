package br.edu.infnet.uanderson.exercicio06;

/*
 * Exercício 6 - Criação de pedidos com os dois construtores.
 */
public class CadastroPedidos {

    public static void main(String[] args) {
        Pedido pedido1 = new Pedido("ABC1234", 12.5, "Niterói/RJ");   // construtor completo
        Pedido pedido2 = new Pedido("XYZ9876", 60.0, "São Paulo/SP"); // construtor completo
        Pedido pedido3 = new Pedido("LOG2026", 3.2);                  // construtor com destino padrão

        System.out.println("=== PEDIDOS CADASTRADOS ===");
        imprimir(pedido1);
        imprimir(pedido2);
        imprimir(pedido3);
    }

    private static void imprimir(Pedido pedido) {
        System.out.println("\nCódigo : " + pedido.getCodigo());
        System.out.println("Peso   : " + pedido.getPeso() + " kg");
        System.out.println("Destino: " + pedido.getDestino());
    }
}
