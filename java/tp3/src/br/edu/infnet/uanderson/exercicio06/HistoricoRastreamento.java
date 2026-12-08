package br.edu.infnet.uanderson.exercicio06;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * Exercício 6 - Histórico de rastreamento (componente reutilizável).
 *
 * Em vez de cada classe guardar só uma String com o status atual, ela passa
 * a COMPOR um HistoricoRastreamento ("tem um" histórico). Toda a lógica de
 * rastreamento (registrar evento, descobrir o status atual, listar a linha
 * do tempo) fica concentrada aqui, em um único lugar.
 *
 * Encapsulamento: a lista interna nunca é exposta diretamente; getEventos()
 * devolve uma visão somente leitura, e o único jeito de alterar o histórico
 * é registrar um novo evento.
 */
public final class HistoricoRastreamento {

    private final List<EventoRastreamento> eventos = new ArrayList<>();

    public HistoricoRastreamento(String eventoInicial) {
        registrar(eventoInicial);
    }

    /** Registra um novo evento com a data/hora atual. */
    public void registrar(String descricao) {
        eventos.add(new EventoRastreamento(descricao, LocalDateTime.now()));
    }

    /** O status atual é sempre o último evento registrado. */
    public String statusAtual() {
        return eventos.get(eventos.size() - 1).descricao();
    }

    public List<EventoRastreamento> getEventos() {
        return Collections.unmodifiableList(eventos);
    }

    public int quantidadeEventos() {
        return eventos.size();
    }
}
