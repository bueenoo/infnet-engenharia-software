package br.edu.infnet.uanderson.comum;

/*
 * Endereço de entrega (reaproveitado do Exercício 10 do TP2).
 *
 * Classe imutável: atributos private final, sem setters. É compartilhada por
 * todos os exercícios do TP3, porque todo Pedido "tem um" Endereco (composição).
 */
public class Endereco {

    private final String rua;
    private final String numero;
    private final String cidade;
    private final String uf;

    public Endereco(String rua, String numero, String cidade, String uf) {
        if (rua == null || rua.isBlank() || cidade == null || cidade.isBlank()) {
            throw new IllegalArgumentException("Rua e cidade são obrigatórias no endereço.");
        }
        this.rua = rua.trim();
        this.numero = (numero == null || numero.isBlank()) ? "s/n" : numero.trim();
        this.cidade = cidade.trim();
        this.uf = (uf == null) ? "" : uf.trim().toUpperCase();
    }

    public String getRua() {
        return rua;
    }

    public String getNumero() {
        return numero;
    }

    public String getCidade() {
        return cidade;
    }

    public String getUf() {
        return uf;
    }

    /** Endereço em uma linha: "Rua X, 123 - Cidade/UF". */
    public String getEnderecoFormatado() {
        String cidadeUf = uf.isEmpty() ? cidade : cidade + "/" + uf;
        return rua + ", " + numero + " - " + cidadeUf;
    }

    @Override
    public String toString() {
        return getEnderecoFormatado();
    }
}
