package br.edu.infnet.uanderson;

import java.util.Scanner;

public class MenuLogistica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE LOGÍSTICA - MENU PRINCIPAL ===");
            System.out.println("1. Converter Temperatura (Celsius para Fahrenheit)");
            System.out.println("2. Converter Distância (Km para Milhas)");
            System.out.println("3. Classificar Pedido por Peso");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção (1-4): ");

            opcao = scanner.nextInt();


            switch (opcao) {
                case 1:
                    converterTemperatura(scanner);
                    break;
                case 2:
                    converterDistancia(scanner);
                    break;
                case 3:
                    classificarPedido(scanner);
                    break;
                case 4:
                    System.out.println("\nEncerrando o sistema de logística. Até logo!");
                    break;
                default:
                    System.out.println("\nOpção inválida! Digite um número de 1 a 4.");
            }

        } while (opcao != 4);

        scanner.close();
    }

    private static void converterTemperatura(Scanner scanner) {
        System.out.print("\nDigite a temperatura em Celsius (°C): ");
        double celsius = scanner.nextDouble();
        double fahrenheit = (celsius * 9 / 5) + 32;
        System.out.printf("-> %.2f °C equivalem a %.2f °F%n", celsius, fahrenheit);
    }


    private static void converterDistancia(Scanner scanner) {
        System.out.print("\nDigite a distância em Quilômetros (Km): ");
        double km = scanner.nextDouble();

        if (km < 0) {
            System.out.println("Erro: A distância não pode ser negativa.");
            return;
        }

        double milhas = km / 1.60934;
        System.out.printf("-> %.2f Km equivalem a %.2f milhas%n", km, milhas);
    }

    private static void classificarPedido(Scanner scanner) {
        System.out.print("\nDigite o peso do pedido (em kg): ");
        double peso = scanner.nextDouble();

        if (peso < 0) {
            System.out.println("Erro: O peso do pedido não pode ser negativo.");
        } else if (peso > 50.0) {
            System.out.println("-> Classificação: URGENTE");
        } else if (peso >= 10.0) {
            System.out.println("-> Classificação: PADRÃO");
        } else {
            System.out.println("-> Classificação: LEVE");
        }
    }

}
