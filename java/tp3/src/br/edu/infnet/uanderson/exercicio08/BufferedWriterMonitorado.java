package br.edu.infnet.uanderson.exercicio08;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;

/*
 * Exercício 8 - BufferedWriter que avisa no console quando é fechado.
 *
 * Funciona exatamente como um BufferedWriter comum; a única diferença é que
 * close() imprime uma mensagem antes de fechar. Serve apenas para TORNAR
 * VISÍVEL o momento em que o try-with-resources fecha o recurso, inclusive
 * quando a escrita falha no meio.
 */
public class BufferedWriterMonitorado extends BufferedWriter {

    private final String nome;

    public BufferedWriterMonitorado(Writer destino, String nome) {
        super(destino);
        this.nome = nome;
        System.out.println("   [recurso] Writer de \"" + nome + "\" aberto com sucesso.");
    }

    @Override
    public void close() throws IOException {
        System.out.println("   [recurso] close() chamado automaticamente em \"" + nome
                + "\" (buffer descarregado e arquivo fechado).");
        super.close();
    }
}
