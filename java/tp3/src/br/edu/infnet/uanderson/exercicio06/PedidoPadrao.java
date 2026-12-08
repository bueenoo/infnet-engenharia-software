package br.edu.infnet.uanderson.exercicio06;

import br.edu.infnet.uanderson.comum.Endereco;
import br.edu.infnet.uanderson.exercicio03.Pedido;

import java.util.List;

/*
 * Exercício 6 - PedidoPadrao com rastreamento por COMPOSIÇÃO.
 *
 *   - herança:    PedidoPadrao "é um" Pedido          (extends)
 *   - interface:  PedidoPadrao "pode ser rastreado"   (implements Rastreavel)
 *   - composição: PedidoPadrao "tem um" histórico     (atributo HistoricoRastreamento)
 *
 * Os métodos de Rastreavel apenas DELEGAM ao objeto histórico composto.
 */
public class PedidoPadrao extends Pedido implements Rastreavel {

    private final HistoricoRastreamento historico;

    public PedidoPadrao(String codigo, double peso, Endereco endereco) {
        super(codigo, peso, endereco);
        this.historico = new HistoricoRastreamento("Pedido registrado - aguardando coleta");
    }

    public void registrarEvento(String descricao) {
        historico.registrar(descricao);
    }

    @Override
    public double calcularCustoTotal() {
        return calcularCustoBase();
    }

    @Override
    public String statusAtual() {
        return "Pedido padrão " + getCodigo() + " -> " + historico.statusAtual()
                + " (" + historico.quantidadeEventos() + " evento(s))";
    }

    @Override
    public List<EventoRastreamento> historico() {
        return historico.getEventos();
    }

    @Override
    public String getDescricaoCompleta() {
        return super.getDescricaoCompleta() + " | Padrão";
    }
}
