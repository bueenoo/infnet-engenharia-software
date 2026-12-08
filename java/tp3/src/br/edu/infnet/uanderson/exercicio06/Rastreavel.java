package br.edu.infnet.uanderson.exercicio06;

import java.util.List;

/*
 * Exercício 6 - Contrato de rastreamento.
 *
 * O método statusAtual() é o mesmo do Exercício 5. Foi acrescentado
 * historico(), para que qualquer Rastreavel exponha sua linha do tempo,
 * agora que as classes guardam a lista completa de eventos.
 */
public interface Rastreavel {

    String statusAtual();

    List<EventoRastreamento> historico();
}
