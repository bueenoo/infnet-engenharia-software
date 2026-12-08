package br.edu.infnet.uanderson.exercicio02;

import br.edu.infnet.uanderson.comum.Endereco;

/*
 * Exercício 2 - Pedido abstrato com duas subclasses concretas.
 */
public class Exercicio02 {

    public static void main(String[] args) {
        Endereco niteroi = new Endereco("Rua da Conceição", "45", "Niterói", "RJ");
        Endereco saoPaulo = new Endereco("Av. Paulista", "1578", "São Paulo", "SP");

        PedidoPadrao padrao = new PedidoPadrao("PAD0001", 12.5, niteroi);
        PedidoExpresso expresso = new PedidoExpresso("EXP0001", 12.5, saoPaulo, 30.00);

        System.out.println("=== HIERARQUIA: Pedido (abstract) -> PedidoPadrao / PedidoExpresso ===\n");
        System.out.println(padrao.getDescricaoCompleta());
        System.out.printf("  Custo total: R$ %.2f%n", padrao.calcularCustoTotal());
        System.out.println(expresso.getDescricaoCompleta());
        System.out.printf("  Custo total: R$ %.2f%n%n", expresso.calcularCustoTotal());

        // Os dois objetos podem ser referenciados pelo tipo da superclasse...
        Pedido referencia1 = padrao;
        Pedido referencia2 = expresso;
        System.out.println("Referência do tipo Pedido aponta para: "
                + referencia1.getClass().getSimpleName() + " e " + referencia2.getClass().getSimpleName());

        // ...mas o Pedido em si não pode mais ser instanciado.
        //
        // Pedido semTipo = new Pedido("ERR0001", 5.0, niteroi);
        //
        // Se a linha acima for descomentada, o código NÃO compila. O javac acusa:
        //     error: Pedido is abstract; cannot be instantiated
        // (no IntelliJ: "'Pedido' is abstract; cannot be instantiated").
        // Uma classe abstrata representa um conceito incompleto; só as
        // subclasses concretas (PedidoPadrao, PedidoExpresso) geram objetos.
        System.out.println("\n'new Pedido(...)' está comentado: Pedido é abstrata e não pode ser instanciada.");
    }
}
