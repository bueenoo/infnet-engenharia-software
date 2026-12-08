package br.edu.infnet.uanderson.exercicio06;

import br.edu.infnet.uanderson.comum.Endereco;

import java.util.List;

/*
 * Exercício 6 - Rastreamento com interface (Rastreavel) + composição
 * (HistoricoRastreamento).
 *
 * O laço final trata pedidos e devoluções da mesma forma, pelo contrato
 * Rastreavel; cada objeto delega ao seu próprio histórico.
 */
public class Exercicio06 {

    public static void main(String[] args) {
        PedidoPadrao padrao = new PedidoPadrao("PAD0001", 12.5,
                new Endereco("Rua da Conceição", "45", "Niterói", "RJ"));
        PedidoExpresso expresso = new PedidoExpresso("EXP0001", 3.2,
                new Endereco("Av. Paulista", "1578", "São Paulo", "SP"), 45.50);
        Devolucao devolucao = new Devolucao("DEV0001", "PAD0099", "produto com defeito");

        padrao.registrarEvento("Coletado no centro de distribuição");
        padrao.registrarEvento("Em trânsito para Niterói/RJ");

        expresso.registrarEvento("Coletado (prioridade expressa)");
        expresso.registrarEvento("Saiu para entrega");
        expresso.registrarEvento("Entregue ao destinatário");

        devolucao.registrarEvento("Coletada na casa do cliente");

        List<Rastreavel> rastreaveis = List.of(padrao, expresso, devolucao);

        System.out.println("=== STATUS ATUAL (delegado ao HistoricoRastreamento) ===\n");
        for (Rastreavel item : rastreaveis) {
            System.out.println("- " + item.statusAtual());
        }

        System.out.println("\n=== LINHA DO TEMPO COMPLETA ===");
        for (Rastreavel item : rastreaveis) {
            System.out.println("\n" + item.statusAtual());
            int n = 1;
            for (EventoRastreamento evento : item.historico()) {
                System.out.println("    " + (n++) + ". " + evento);
            }
        }

        // A lista devolvida é somente leitura: o histórico não pode ser apagado por fora.
        try {
            padrao.historico().clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("\nTentativa de apagar o histórico por fora bloqueada (lista somente leitura).");
        }
    }
}
