package br.edu.infnet.uanderson.exercicio09;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/*
 * Exercício 9 - Pedido com prioridade do tipo enum.
 *
 * Construtores:
 *  - (codigo, peso, destino, prioridade): prioridade informada explicitamente;
 *  - (codigo, peso, destino): prioridade calculada pelo peso (Prioridade.porPeso);
 *  - (codigo, peso): destino padrão e prioridade calculada pelo peso.
 *
 * A prioridade pode ser alterada depois (ex.: a gerente promove um pedido
 * leve a urgente), mas nunca para null.
 */
public class Pedido {

    public static final String DESTINO_PADRAO = "Centro de Distribuição - Rio de Janeiro/RJ";

    private static final DateTimeFormatter FORMATO_DATA_HORA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private final String codigo;
    private double peso;
    private final String destino;
    private Prioridade prioridade;
    private final LocalDateTime criadoEm;

    public Pedido(String codigo, double peso, String destino, Prioridade prioridade) {
        if (!pesoValido(peso)) {
            throw new IllegalArgumentException("Peso inválido para o pedido " + codigo + ": " + peso);
        }
        if (prioridade == null) {
            throw new IllegalArgumentException("A prioridade do pedido " + codigo + " não pode ser nula.");
        }
        this.codigo = codigo;
        this.peso = peso;
        this.destino = destino;
        this.prioridade = prioridade;
        this.criadoEm = LocalDateTime.now();
    }

    public Pedido(String codigo, double peso, String destino) {
        this(codigo, peso, destino, Prioridade.porPeso(peso));
    }

    public Pedido(String codigo, double peso) {
        this(codigo, peso, DESTINO_PADRAO);
    }

    private static boolean pesoValido(double peso) {
        return peso > 0 && !Double.isInfinite(peso);
    }

    public double getPeso() {
        return peso;
    }

    public boolean setPeso(double novoPeso) {
        if (!pesoValido(novoPeso)) {
            return false;
        }
        this.peso = novoPeso;
        return true;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    /** Altera a prioridade; devolve false (sem alterar nada) se receber null. */
    public boolean setPrioridade(Prioridade novaPrioridade) {
        if (novaPrioridade == null) {
            return false;
        }
        this.prioridade = novaPrioridade;
        return true;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDestino() {
        return destino;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public String getDescricaoCompleta() {
        return String.format(PT_BR,
                "Pedido %s | Peso: %.2f kg | Destino: %s | Prioridade: %s | Criado em: %s",
                codigo, peso, destino, prioridade.getDescricao(), criadoEm.format(FORMATO_DATA_HORA));
    }

    @Override
    public String toString() {
        return getDescricaoCompleta();
    }
}
