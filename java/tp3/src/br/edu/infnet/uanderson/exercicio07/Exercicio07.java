package br.edu.infnet.uanderson.exercicio07;

import br.edu.infnet.uanderson.comum.Endereco;

import java.util.ArrayList;
import java.util.List;

/*
 * Exercício 7 - Tratamento controlado de peso inválido e destino não atendido.
 *
 * Cada tentativa de criação fica em seu próprio try/catch/finally:
 *  - catch (IllegalArgumentException)  -> peso zero ou negativo;
 *  - catch (DestinoInvalidoException)  -> cidade fora da lista atendida;
 *  - finally                           -> roda SEMPRE, com ou sem erro.
 * Um erro em uma tentativa não impede as tentativas seguintes.
 */
public class Exercicio07 {

    private static final List<Pedido> pedidosCriados = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("Cidades atendidas: " + Pedido.CIDADES_ATENDIDAS + "\n");

        Endereco niteroi = new Endereco("Rua da Conceição", "45", "Niterói", "RJ");
        Endereco saoPaulo = new Endereco("Av. Paulista", "1578", "SAO PAULO", "SP"); // sem acento, maiúsculas
        Endereco manaus = new Endereco("Av. Eduardo Ribeiro", "520", "Manaus", "AM");

        criarPedidoPadrao("PAD0001", 12.5, niteroi);          // sucesso
        criarPedidoExpresso("EXP0001", 3.2, saoPaulo, 45.50); // sucesso
        criarPedidoPadrao("PAD0002", 0.0, niteroi);           // peso zero
        criarPedidoExpresso("EXP0002", -4.0, saoPaulo, 30.0); // peso negativo
        criarPedidoPadrao("PAD0003", 8.0, manaus);            // destino não atendido
        criarPedidoExpresso("EXP0003", 2.0, manaus, 20.0);    // destino não atendido

        System.out.println("=== RESULTADO ===");
        System.out.println("Pedidos criados com sucesso: " + pedidosCriados.size() + " de 6 tentativas");
        for (Pedido p : pedidosCriados) {
            System.out.println("  " + p.getDescricaoCompleta());
        }
        System.out.println("O programa continuou rodando até o fim, mesmo com 4 tentativas inválidas.");
    }

    private static void criarPedidoPadrao(String codigo, double peso, Endereco endereco) {
        System.out.println(">> Tentando criar pedido PADRÃO " + codigo + " (" + peso + " kg, "
                + endereco.getCidade() + ")");
        try {
            PedidoPadrao pedido = new PedidoPadrao(codigo, peso, endereco);
            pedidosCriados.add(pedido);
            System.out.printf("   OK: pedido criado. Custo total: R$ %.2f%n", pedido.calcularCustoTotal());
        } catch (IllegalArgumentException e) {
            System.out.println("   ERRO DE PESO: " + e.getMessage());
        } catch (DestinoInvalidoException e) {
            System.out.println("   ERRO DE DESTINO: " + e.getMessage()
                    + " Pedido não pode ser despachado para " + e.getCidade() + ".");
        } finally {
            System.out.println("   [finally] Tentativa de criação do pedido " + codigo + " concluída.\n");
        }
    }

    private static void criarPedidoExpresso(String codigo, double peso, Endereco endereco, double taxa) {
        System.out.println(">> Tentando criar pedido EXPRESSO " + codigo + " (" + peso + " kg, "
                + endereco.getCidade() + ")");
        try {
            PedidoExpresso pedido = new PedidoExpresso(codigo, peso, endereco, taxa);
            pedidosCriados.add(pedido);
            System.out.printf("   OK: pedido criado. Custo total: R$ %.2f%n", pedido.calcularCustoTotal());
        } catch (IllegalArgumentException e) {
            System.out.println("   ERRO DE PESO: " + e.getMessage());
        } catch (DestinoInvalidoException e) {
            System.out.println("   ERRO DE DESTINO: " + e.getMessage()
                    + " Pedido não pode ser despachado para " + e.getCidade() + ".");
        } finally {
            System.out.println("   [finally] Tentativa de criação do pedido " + codigo + " concluída.\n");
        }
    }
}
