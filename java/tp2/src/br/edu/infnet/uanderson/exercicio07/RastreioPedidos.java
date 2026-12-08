package br.edu.infnet.uanderson.exercicio07;

/*
 * Exercício 7 - Cinco pedidos criados em sequência, cada um com seu instante de criação.
 *
 * Uma pausa curta entre as criações simula a chegada dos pedidos em momentos
 * diferentes; sem ela, os cinco objetos seriam criados no mesmo milissegundo
 * e os horários registrados ficariam iguais.
 */
public class RastreioPedidos {

    private static final long INTERVALO_ENTRE_PEDIDOS_MS = 250;

    public static void main(String[] args) {
        Pedido[] pedidos = new Pedido[5];

        pedidos[0] = new Pedido("ABC1234", 12.5, "Niterói/RJ");
        aguardar();
        pedidos[1] = new Pedido("XYZ9876", 60.0, "São Paulo/SP");
        aguardar();
        pedidos[2] = new Pedido("LOG2026", 3.2);
        aguardar();
        pedidos[3] = new Pedido("RJX0001", 25.75, "Belo Horizonte/MG");
        aguardar();
        pedidos[4] = new Pedido("SPZ4321", 8.0);

        System.out.println("=== RASTREIO DE PEDIDOS ===\n");
        for (Pedido pedido : pedidos) {
            System.out.println(pedido.getDescricaoCompleta());
        }
    }

    private static void aguardar() {
        try {
            Thread.sleep(INTERVALO_ENTRE_PEDIDOS_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // preserva o sinal de interrupção
        }
    }
}
