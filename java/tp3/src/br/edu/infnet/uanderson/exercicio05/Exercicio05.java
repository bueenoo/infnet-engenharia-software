package br.edu.infnet.uanderson.exercicio05;

import br.edu.infnet.uanderson.comum.Endereco;

import java.util.List;

/*
 * Exercício 5 - Coleção heterogênea de objetos Rastreavel.
 *
 * Pedidos e devoluções não têm superclasse comum (além de Object), mas
 * compartilham o contrato Rastreavel. Por isso cabem na mesma List<Rastreavel>
 * e são percorridos com uma única chamada statusAtual(), sem instanceof.
 */
public class Exercicio05 {

    public static void main(String[] args) {
        PedidoPadrao padrao = new PedidoPadrao("PAD0001", 12.5,
                new Endereco("Rua da Conceição", "45", "Niterói", "RJ"));
        PedidoExpresso expresso = new PedidoExpresso("EXP0001", 3.2,
                new Endereco("Av. Paulista", "1578", "São Paulo", "SP"), 45.50);
        PedidoPadrao padraoEntregue = new PedidoPadrao("PAD0002", 60.0,
                new Endereco("Rua da Bahia", "1148", "Belo Horizonte", "MG"));
        Devolucao devolucao = new Devolucao("DEV0001", "PAD0099", "produto com defeito");

        // Atualizações de estado: cada objeto passa a ter um status diferente
        expresso.atualizarEtapa("Em trânsito - saiu para entrega");
        padraoEntregue.atualizarEtapa("Entregue ao destinatário");
        devolucao.atualizarSituacao("Coletada, a caminho do centro de distribuição");

        List<Rastreavel> rastreaveis = List.of(padrao, expresso, padraoEntregue, devolucao);

        System.out.println("=== PAINEL DE RASTREAMENTO (pedidos e devoluções juntos) ===\n");
        for (Rastreavel item : rastreaveis) {
            System.out.println("- " + item.statusAtual());
        }
    }
}
