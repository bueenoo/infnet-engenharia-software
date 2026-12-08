package br.edu.infnet.uanderson.exercicio06;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/*
 * Exercício 6 - Um evento do histórico de rastreamento.
 *
 * Record imutável: depois de registrado, um evento não muda mais
 * (o histórico só cresce, nunca é reescrito).
 */
public record EventoRastreamento(String descricao, LocalDateTime dataHora) {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public EventoRastreamento {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição do evento é obrigatória.");
        }
        if (dataHora == null) {
            throw new IllegalArgumentException("A data/hora do evento é obrigatória.");
        }
        descricao = descricao.trim();
    }

    @Override
    public String toString() {
        return dataHora.format(FORMATO) + " - " + descricao;
    }
}
