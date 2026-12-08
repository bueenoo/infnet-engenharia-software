package br.edu.infnet.uanderson.exercicio04;

import br.edu.infnet.uanderson.comum.Endereco;
import br.edu.infnet.uanderson.exercicio03.Pedido;
import br.edu.infnet.uanderson.exercicio03.PedidoExpresso;
import br.edu.infnet.uanderson.exercicio03.PedidoPadrao;

import java.util.List;
import java.util.Locale;

/*
 * Exercício 4 - Despacho polimórfico.
 *
 * Reaproveita a hierarquia do Exercício 3. A lista é do tipo List<Pedido>,
 * mas guarda objetos PedidoPadrao e PedidoExpresso misturados. O laço chama
 * calcularCustoTotal() sem nenhum if/instanceof: quem decide qual fórmula
 * usar é a JVM, em tempo de execução, olhando o tipo real de cada objeto.
 */
public class Exercicio04 {

    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    public static void main(String[] args) {
        List<Pedido> pedidos = List.of(
                new PedidoPadrao("PAD0001", 12.5, new Endereco("Rua da Conceição", "45", "Niterói", "RJ")),
                new PedidoExpresso("EXP0001", 3.2, new Endereco("Av. Paulista", "1578", "São Paulo", "SP"), 45.50),
                new PedidoPadrao("PAD0002", 60.0, new Endereco("Rua da Bahia", "1148", "Belo Horizonte", "MG")),
                new PedidoExpresso("EXP0002", 25.75, new Endereco("Rua XV de Novembro", "300", "Curitiba", "PR"), 30.00),
                new PedidoPadrao("PAD0003", 4.3, new Endereco("Av. Sete de Setembro", "200", "Salvador", "BA"))
        );

        System.out.println("=== DESPACHO DE PEDIDOS (padrão e expresso misturados) ===\n");

        double custoTotalGeral = 0;
        for (Pedido pedido : pedidos) {
            double custo = pedido.calcularCustoTotal();   // chamada polimórfica, sem if/instanceof
            custoTotalGeral += custo;
            System.out.printf(PT_BR, "%-55s -> R$ %8.2f%n",
                    pedido.getCodigo() + " (" + pedido.getClass().getSimpleName() + ")", custo);
        }

        System.out.println("-".repeat(70));
        System.out.printf(PT_BR, "Custo total de %d pedidos: R$ %.2f%n%n", pedidos.size(), custoTotalGeral);

        System.out.println("Por que funcionou: a variável é do tipo Pedido, mas cada objeto \"lembra\" a classe "
                + "com que foi criado. Em tempo de execução a JVM usa a ligação dinâmica: procura "
                + "calcularCustoTotal() na classe real do objeto (PedidoPadrao ou PedidoExpresso) e executa "
                + "aquela versão sobrescrita. O tipo da referência só define QUAIS métodos podem ser chamados; "
                + "o tipo do objeto define QUAL implementação roda.");
    }
}
