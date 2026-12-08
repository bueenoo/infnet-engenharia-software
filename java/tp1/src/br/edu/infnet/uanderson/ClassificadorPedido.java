package br.edu.infnet.uanderson;


import java.util.Scanner;

public class ClassificadorPedido {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o peso do pedido (em kg): ");
        double peso = scanner.nextDouble();

        if (peso < 0) {
            System.out.println("Erro: O peso do pedido não pode ser negativo. Digite um valor válido.");
        }

        /*
         * Justificativa dos limites de peso:
         * - Acima de 50 kg: Carga muito pesada, requer logística especial e envio "Urgente".
         * - De 10 kg a 50 kg: Encomenda de médio porte, mantida no fluxo de transporte "Padrão".
         * - Abaixo de 10 kg: Pacote pequeno de fácil manuseio, classificado como "Leve".
         */

        else if (peso > 50.0) {
            System.out.println("Classificação do Pedido: URGENTE");
        } else if (peso >= 10.0) {
            System.out.println("Classificação do Pedido: PADRÃO");
        } else {
            System.out.println("Classificação do Pedido: LEVE");
        }

        scanner.close();
    }


}
