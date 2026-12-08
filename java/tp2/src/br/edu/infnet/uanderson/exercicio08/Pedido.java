package br.edu.infnet.uanderson.exercicio08;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/*
 * Exercício 8 - Encapsulamento do peso.
 *
 * Todos os atributos são private. O peso só pode ser alterado pelo setPeso,
 * que rejeita valores menores ou iguais a zero: nesse caso o valor anterior
 * é mantido e o método devolve false (indicador de falha).
 *
 * O construtor usa a mesma regra. Como um construtor não tem como "devolver
 * false", ele lança IllegalArgumentException: assim nem um Pedido novo pode
 * nascer com peso inválido. Com isso, todo caminho de escrita do peso passa
 * pela mesma validação (pesoValido).
 */
public class Pedido {

    public static final String DESTINO_PADRAO = "Centro de Distribuição - Rio de Janeiro/RJ";

    private static final DateTimeFormatter FORMATO_DATA_HORA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private final String codigo;
    private double peso;
    private final String destino;
    private final LocalDateTime criadoEm;

    public Pedido(String codigo, double peso, String destino) {
        if (!pesoValido(peso)) {
            throw new IllegalArgumentException("Peso inválido para o pedido " + codigo + ": " + peso);
        }
        this.codigo = codigo;
        this.peso = peso;
        this.destino = destino;
        this.criadoEm = LocalDateTime.now();
    }

    public Pedido(String codigo, double peso) {
        this(codigo, peso, DESTINO_PADRAO);
    }

    /** Regra única de validação do peso, usada pelo construtor e pelo setter. */
    private static boolean pesoValido(double peso) {
        // "peso > 0" é falso para NaN, então NaN também é rejeitado;
        // infinito é rejeitado explicitamente.
        return peso > 0 && !Double.isInfinite(peso);
    }

    public double getPeso() {
        return peso;
    }

    /**
     * Altera o peso somente se o novo valor for maior que zero.
     *
     * @return true se o peso foi alterado; false se o valor foi rejeitado
     *         (nesse caso o peso anterior é preservado).
     */
    public boolean setPeso(double novoPeso) {
        if (!pesoValido(novoPeso)) {
            return false;
        }
        this.peso = novoPeso;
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
        return String.format(PT_BR, "Pedido %s | Peso: %.2f kg | Destino: %s | Criado em: %s",
                codigo, peso, destino, criadoEm.format(FORMATO_DATA_HORA));
    }

    @Override
    public String toString() {
        return getDescricaoCompleta();
    }
}
