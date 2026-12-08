package br.edu.infnet.uanderson.exercicio07;

import br.edu.infnet.uanderson.comum.Endereco;
import br.edu.infnet.uanderson.exercicio06.EventoRastreamento;
import br.edu.infnet.uanderson.exercicio06.HistoricoRastreamento;
import br.edu.infnet.uanderson.exercicio06.Rastreavel;

import java.util.List;

/*
 * Exercício 7 - PedidoPadrao (versão final da hierarquia).
 *
 * Reúne tudo o que foi construído: herança (Pedido), contrato abstrato
 * (calcularCustoTotal), interface Rastreavel e composição com
 * HistoricoRastreamento (reaproveitados do Exercício 6). O construtor
 * propaga (throws) a exceção checada lançada pela superclasse.
 */
public class PedidoPadrao extends Pedido implements Rastreavel {

    private final HistoricoRastreamento historico;

    public PedidoPadrao(String codigo, double peso, Endereco endereco) throws DestinoInvalidoException {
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
        return "Pedido padrão " + getCodigo() + " -> " + historico.statusAtual();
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
