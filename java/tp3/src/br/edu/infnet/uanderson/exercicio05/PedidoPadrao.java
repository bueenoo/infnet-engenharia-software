package br.edu.infnet.uanderson.exercicio05;

import br.edu.infnet.uanderson.comum.Endereco;
import br.edu.infnet.uanderson.exercicio03.Pedido;

/*
 * Exercício 5 - PedidoPadrao rastreável.
 *
 * Continua estendendo o Pedido abstrato do Exercício 3 (herança) e agora
 * também implementa Rastreavel (interface). O status é guardado em um
 * atributo novo, "etapa", que começa em "Aguardando coleta".
 */
public class PedidoPadrao extends Pedido implements Rastreavel {

    private String etapa;

    public PedidoPadrao(String codigo, double peso, Endereco endereco) {
        super(codigo, peso, endereco);
        this.etapa = "Aguardando coleta";
    }

    public void atualizarEtapa(String novaEtapa) {
        if (novaEtapa == null || novaEtapa.isBlank()) {
            throw new IllegalArgumentException("A etapa do pedido não pode ser vazia.");
        }
        this.etapa = novaEtapa.trim();
    }

    @Override
    public double calcularCustoTotal() {
        return calcularCustoBase();
    }

    @Override
    public String statusAtual() {
        return "Pedido padrão " + getCodigo() + " -> " + etapa
                + " (destino: " + getEndereco().getCidade() + ", prazo de até 5 dias úteis)";
    }

    @Override
    public String getDescricaoCompleta() {
        return super.getDescricaoCompleta() + " | Padrão";
    }
}
