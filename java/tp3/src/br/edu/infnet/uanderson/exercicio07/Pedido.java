package br.edu.infnet.uanderson.exercicio07;

import br.edu.infnet.uanderson.comum.Endereco;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

/*
 * Exercício 7 - Pedido abstrato com validações por exceção.
 *
 * O construtor recusa duas situações que antes "quebravam" o sistema:
 *  1) peso menor ou igual a zero -> IllegalArgumentException (não checada);
 *  2) cidade fora da lista de destinos atendidos -> DestinoInvalidoException
 *     (checada, criada para este TP).
 *
 * Como a exceção é lançada ANTES de o objeto ficar pronto, nunca existe um
 * Pedido com peso inválido ou destino não atendido.
 */
public abstract class Pedido {

    public static final double CUSTO_POR_KG = 5.00;

    /** Lista fixa de cidades atendidas (comparação sem acento e sem diferenciar maiúsculas). */
    public static final List<String> CIDADES_ATENDIDAS = List.of(
            "Rio de Janeiro", "Niterói", "São Paulo", "Belo Horizonte", "Curitiba", "Vitória");

    private static final Set<String> CIDADES_NORMALIZADAS = CIDADES_ATENDIDAS.stream()
            .map(Pedido::normalizar)
            .collect(Collectors.toUnmodifiableSet());

    protected static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private final String codigo;
    private final double peso;
    private final Endereco endereco;

    protected Pedido(String codigo, double peso, Endereco endereco) throws DestinoInvalidoException {
        if (peso <= 0 || Double.isNaN(peso) || Double.isInfinite(peso)) {
            throw new IllegalArgumentException("Peso inválido para o pedido " + codigo + ": " + peso
                    + " kg (o peso deve ser maior que zero).");
        }
        if (endereco == null) {
            throw new IllegalArgumentException("O endereço do pedido " + codigo + " é obrigatório.");
        }
        if (!cidadeAtendida(endereco.getCidade())) {
            throw new DestinoInvalidoException(endereco.getCidade());
        }
        this.codigo = codigo;
        this.peso = peso;
        this.endereco = endereco;
    }

    public static boolean cidadeAtendida(String cidade) {
        return cidade != null && CIDADES_NORMALIZADAS.contains(normalizar(cidade));
    }

    /** "  SÃO paulo " -> "sao paulo": remove acentos, espaços extras e caixa. */
    private static String normalizar(String texto) {
        String semAcento = Normalizer.normalize(texto.trim(), Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        return semAcento.toLowerCase(Locale.ROOT).replaceAll("\\s+", " ");
    }

    public abstract double calcularCustoTotal();

    public String getCodigo() {
        return codigo;
    }

    public double getPeso() {
        return peso;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public double calcularCustoBase() {
        return peso * CUSTO_POR_KG;
    }

    public String getDescricaoCompleta() {
        return String.format(PT_BR, "Pedido %s | Peso: %6.2f kg | Destino: %s",
                codigo, peso, endereco.getEnderecoFormatado());
    }

    @Override
    public String toString() {
        return getDescricaoCompleta();
    }
}
