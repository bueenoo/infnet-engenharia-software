package br.edu.infnet.uanderson.exercicio05;

/*
 * Exercício 5 - Contrato de rastreamento.
 *
 * Uma interface descreve uma CAPACIDADE ("pode ser rastreado"), não um
 * parentesco. Por isso qualquer classe pode implementá-la, seja ela um
 * Pedido ou não (como Devolucao), e uma classe pode implementar várias
 * interfaces ao mesmo tempo, mas só pode estender uma superclasse.
 */
public interface Rastreavel {

    /** Descrição legível do status atual do objeto rastreado. */
    String statusAtual();
}
