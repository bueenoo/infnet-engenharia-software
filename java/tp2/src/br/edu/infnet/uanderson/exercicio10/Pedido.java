package br.edu.infnet.uanderson.exercicio10;

import br.edu.infnet.uanderson.exercicio09.Prioridade;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/*
 * Exercício 10 - Versão final do Pedido.
 *
 * Novidades:
 *  - Composição: o destino deixa de ser uma String e passa a ser um objeto
 *    Endereco. O Pedido "tem um" Endereco.
 *  - Contador estático: totalPedidosCriados pertence à classe, não a cada
 *    objeto, então existe uma única contagem compartilhada por todos os pedidos.
 *
 * Todos os construtores terminam no construtor completo (via this(...)), e é
 * nele que o contador é incrementado. Assim todo construtor incrementa a
 * contagem exatamente uma vez. O incremento ocorre só depois das validações,
 * para que um pedido recusado não seja contado.
 *
 * O enum Prioridade do Exercício 9 é reaproveitado por import.
 */
public class Pedido {

    public static final Endereco ENDERECO_PADRAO =
            new Endereco("Av. Brasil", "1000", "Rio de Janeiro", "RJ");

    private static final DateTimeFormatter FORMATO_DATA_HORA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");
    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    // private: só a própria classe altera; leitura por Pedido.getTotalPedidosCriados()
    private static int totalPedidosCriados = 0;

    private final String codigo;
    private double peso;
    private final Endereco endereco;
    private Prioridade prioridade;
    private final LocalDateTime criadoEm;

    public Pedido(String codigo, double peso, Endereco endereco, Prioridade prioridade) {
        if (!pesoValido(peso)) {
            throw new IllegalArgumentException("Peso inválido para o pedido " + codigo + ": " + peso);
        }
        if (endereco == null) {
            throw new IllegalArgumentException("O endereço do pedido " + codigo + " é obrigatório.");
        }
        if (prioridade == null) {
            throw new IllegalArgumentException("A prioridade do pedido " + codigo + " não pode ser nula.");
        }
        this.codigo = codigo;
        this.peso = peso;
        this.endereco = endereco;
        this.prioridade = prioridade;
        this.criadoEm = LocalDateTime.now();

        totalPedidosCriados++;
    }

    public Pedido(String codigo, double peso, Endereco endereco) {
        this(codigo, peso, endereco, Prioridade.porPeso(peso));
    }

    public Pedido(String codigo, double peso) {
        this(codigo, peso, ENDERECO_PADRAO);
    }

    /** Total de pedidos criados desde o início do programa (acessado pela classe). */
    public static int getTotalPedidosCriados() {
        return totalPedidosCriados;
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

    public Endereco getEndereco() {
        return endereco;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public String getDescricaoCompleta() {
        return String.format(PT_BR,
                "Pedido %s | Peso: %6.2f kg | Prioridade: %-7s | Destino: %s | Criado em: %s",
                codigo, peso, prioridade.getDescricao(), endereco.getEnderecoFormatado(),
                criadoEm.format(FORMATO_DATA_HORA));
    }

    @Override
    public String toString() {
        return getDescricaoCompleta();
    }
}
