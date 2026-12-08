package br.edu.infnet.uanderson;

import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        int totalUrgente = 0;
        int totalPadrao = 0;
        int totalLeve = 0;

        System.out.println("=== Sistema de Classificação de Pedidos ===");

        while (true) {
            System.out.print("\nDigite o peso do pedido em kg (ou -1 para encerrar): ");
            double peso = scanner.nextDouble();

            // 1. Verificação do valor sentinela para encerrar o laço
            if (peso == -1) {
                System.out.println("\nEncerrando o programa...");
                break;
            }


            if (peso < 0) {
                System.out.println("Erro: O peso do pedido não pode ser negativo.");
            }
            // 3. Classificação e incremento dos contadores
            else if (peso > 50.0) {
                System.out.println("Classificação: URGENTE");
                totalUrgente++;
            } else if (peso >= 10.0) {
                System.out.println("Classificação: PADRÃO");
                totalPadrao++;
            } else {
                System.out.println("Classificação: LEVE");
                totalLeve++;
            }
        }


        System.out.println("\n=================================");
        System.out.println("    RESUMO DE PEDIDOS DO DIA    ");
        System.out.println("=================================");
        System.out.println("Pedidos URGENTES: " + totalUrgente);
        System.out.println("Pedidos PADRÃO:   " + totalPadrao);
        System.out.println("Pedidos LEVES:    " + totalLeve);
        System.out.println("Total processado: " + (totalUrgente + totalPadrao + totalLeve));

        scanner.close();
    }
}
