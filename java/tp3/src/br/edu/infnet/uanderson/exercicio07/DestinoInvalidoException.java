package br.edu.infnet.uanderson.exercicio07;

/*
 * Exercício 7 - Exceção de negócio para destino não atendido.
 *
 * Estende Exception, portanto é uma exceção CHECADA: todo código que cria
 * um pedido é obrigado pelo compilador a tratá-la (try/catch) ou a
 * declará-la (throws). Isso faz sentido porque um destino não atendido é
 * uma situação esperada do negócio, não um bug de programação.
 *
 * Guarda a cidade recusada para que quem capturar a exceção possa usá-la.
 */
public class DestinoInvalidoException extends Exception {

    private static final long serialVersionUID = 1L;

    private final String cidade;

    public DestinoInvalidoException(String cidade) {
        super("A cidade \"" + cidade + "\" não está na lista de destinos atendidos.");
        this.cidade = cidade;
    }

    public String getCidade() {
        return cidade;
    }
}
