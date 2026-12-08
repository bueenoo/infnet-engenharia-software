package br.edu.infnet.uanderson.exercicio01;

import java.util.Scanner;

/*
 * Exercício 1 - Leitura de um pedido no formato codigo;peso;destino.
 *
 * O programa lê linhas até o operador digitar "sair", para que vários
 * cenários (válido, vazio, mal formatado) possam ser testados em uma única
 * execução. Cada situação de erro tem sua própria mensagem e nenhuma
 * exceção é lançada: as verificações são feitas antes de usar os dados.
 */
public class LeitorPedido {

    private static final String SEPARADOR = ";";
    private static final int QUANTIDADE_CAMPOS = 3;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== LEITOR DE PEDIDOS ===");
        System.out.println("Formato esperado: codigo;peso;destino  (digite 'sair' para encerrar)");

        while (true) {
            System.out.print("\nDigite o pedido: ");

            // Se a entrada acabar (ex.: Ctrl+D / Ctrl+Z), encerra sem exceção.
            if (!scanner.hasNextLine()) {
                break;
            }

            String linha = scanner.nextLine();

            if (linha.trim().equalsIgnoreCase("sair")) {
                break;
            }

            processarLinha(linha);
        }

        System.out.println("\nLeitor de pedidos encerrado.");
        scanner.close();
    }

    private static void processarLinha(String linha) {
        // 1) Linha vazia ou só com espaços
        if (linha.isBlank()) {
            System.out.println("Erro: a linha está vazia. Digite o pedido no formato codigo;peso;destino.");
            return;
        }

        // 2) Linha sem nenhum separador ';'
        if (!linha.contains(SEPARADOR)) {
            System.out.println("Erro: a linha não contém o separador ';'. Exemplo válido: ABC1234;12.5;Niterói");
            return;
        }

        // O limite -1 mantém campos vazios no final (ex.: "ABC1234;10;"),
        // permitindo detectar o campo faltando em vez de descartá-lo.
        String[] partes = linha.split(SEPARADOR, -1);

        // 3) Quantidade de campos diferente de três
        if (partes.length != QUANTIDADE_CAMPOS) {
            System.out.println("Erro: eram esperados " + QUANTIDADE_CAMPOS
                    + " campos separados por ';', mas foram encontrados " + partes.length + ".");
            return;
        }

        String codigo = partes[0].trim();
        String peso = partes[1].trim();
        String destino = partes[2].trim();

        // 4) Três campos presentes, mas algum deles em branco
        if (codigo.isEmpty() || peso.isEmpty() || destino.isEmpty()) {
            System.out.println("Erro: nenhum campo pode ficar em branco (código, peso e destino são obrigatórios).");
            return;
        }

        System.out.println("Pedido lido com sucesso:");
        System.out.println("  Código : " + codigo);
        System.out.println("  Peso   : " + peso);
        System.out.println("  Destino: " + destino);
    }
}
