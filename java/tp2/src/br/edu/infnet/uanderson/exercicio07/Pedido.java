package br.edu.infnet.uanderson.exercicio07;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/*
 * Exercício 7 - Pedido com registro do instante de criação.
 *
 * criadoEm é preenchido no construtor completo com LocalDateTime.now().
 * Como o construtor reduzido delega para ele via this(...), todo Pedido
 * criado, por qualquer construtor, registra seu instante de criação.
 * O atributo é final: depois de criado, o instante não pode ser alterado.
 */
public class Pedido {

    public static final String DESTINO_PADRAO = "Centro de Distribuição - Rio de Janeiro/RJ";

    // Milissegundos para diferenciar pedidos criados no mesmo segundo.
    private static final DateTimeFormatter FORMATO_DATA_HORA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private String codigo;
    private double peso;
    private String destino;
    private final LocalDateTime criadoEm;

    public Pedido(String codigo, double peso, String destino) {
        this.codigo = codigo;
        this.peso = peso;
        this.destino = destino;
        this.criadoEm = LocalDateTime.now();
    }

    public Pedido(String codigo, double peso) {
        this(codigo, peso, DESTINO_PADRAO);
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPeso() {
        return peso;
    }

    public String getDestino() {
        return destino;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    /** Método de acesso que devolve todos os atributos em uma linha legível. */
    public String getDescricaoCompleta() {
        return String.format(PT_BR, "Pedido %s | Peso: %.2f kg | Destino: %s | Criado em: %s",
                codigo, peso, destino, criadoEm.format(FORMATO_DATA_HORA));
    }

    @Override
    public String toString() {
        return getDescricaoCompleta();
    }
}
