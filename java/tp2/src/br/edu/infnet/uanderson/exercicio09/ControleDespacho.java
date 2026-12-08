package br.edu.infnet.uanderson.exercicio09;

/*
 * Exercício 9 - Uso do enum Prioridade e do record DespachoPedido.
 */
public class ControleDespacho {

    public static void main(String[] args) {
        // Prioridade calculada automaticamente pelo peso
        Pedido pesado = new Pedido("XYZ9876", 60.0, "São Paulo/SP");
        Pedido medio = new Pedido("ABC1234", 12.5, "Niterói/RJ");

        // Prioridade informada explicitamente (pedido leve, mas urgente por decisão da gerente)
        Pedido leveUrgente = new Pedido("MED0042", 2.0, "Hospital Central/RJ", Prioridade.URGENTE);

        System.out.println("=== PEDIDOS ===");
        System.out.println(pesado.getDescricaoCompleta());
        System.out.println(medio.getDescricaoCompleta());
        System.out.println(leveUrgente.getDescricaoCompleta());

        // Reclassificação antes do despacho
        medio.setPrioridade(Prioridade.LEVE);
        System.out.println("\nPedido " + medio.getCodigo() + " reclassificado para: "
                + medio.getPrioridade().getDescricao());

        // Criação dos registros de despacho a partir de pedidos existentes
        DespachoPedido despacho1 = DespachoPedido.de(pesado);
        DespachoPedido despacho2 = DespachoPedido.de(medio);
        DespachoPedido despacho3 = new DespachoPedido(leveUrgente.getCodigo(), leveUrgente.getPrioridade());

        System.out.println("\n=== DESPACHOS REGISTRADOS ===");
        System.out.println(despacho1);
        System.out.println(despacho2);
        System.out.println(despacho3);

        // Métodos de acesso gerados pelo record
        System.out.println("\nCódigo do despacho 3: " + despacho3.codigoPedido());
        System.out.println("Prioridade final do despacho 3: " + despacho3.prioridadeFinal().getDescricao());

        // Valores possíveis do enum
        System.out.print("\nPrioridades disponíveis: ");
        for (Prioridade p : Prioridade.values()) {
            System.out.print(p + " ");
        }
        System.out.println();
    }
}
