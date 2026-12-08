package br.edu.infnet.uanderson.exercicio08;

/*
 * Exercício 8 - Teste da proteção do peso.
 */
public class TestePesoPedido {

    public static void main(String[] args) {
        Pedido pedido = new Pedido("ABC1234", 12.5, "Niterói/RJ");

        System.out.println("=== TESTE DE PROTEÇÃO DO PESO ===\n");
        System.out.println("Peso original: " + pedido.getPeso() + " kg");

        // 1) Tentativa de definir um peso negativo
        boolean alterouNegativo = pedido.setPeso(-30.0);
        System.out.println("\nsetPeso(-30.0) aceito? " + alterouNegativo);
        System.out.println("Peso após a tentativa: " + pedido.getPeso() + " kg");
        System.out.println(pedido.getPeso() == 12.5
                ? "OK: o valor original foi preservado."
                : "FALHA: o peso foi corrompido!");

        // 2) Tentativa de definir peso zero
        boolean alterouZero = pedido.setPeso(0);
        System.out.println("\nsetPeso(0) aceito? " + alterouZero);
        System.out.println("Peso após a tentativa: " + pedido.getPeso() + " kg");

        // 3) Alteração válida
        boolean alterouValido = pedido.setPeso(15.0);
        System.out.println("\nsetPeso(15.0) aceito? " + alterouValido);
        System.out.println("Peso após a alteração: " + pedido.getPeso() + " kg");

        // 4) O construtor também não aceita peso inválido
        System.out.println("\nTentando criar um pedido com peso -5...");
        try {
            new Pedido("ERR0001", -5.0);
            System.out.println("FALHA: o pedido inválido foi criado.");
        } catch (IllegalArgumentException e) {
            System.out.println("Criação recusada: " + e.getMessage());
        }
    }
}
