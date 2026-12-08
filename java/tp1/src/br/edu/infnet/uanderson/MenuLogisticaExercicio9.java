package br.edu.infnet.uanderson;

import java.util.Scanner;

/*
 *  Utilizei IA para auxiliar na organização do menu, aprender novos metodos
 * na integração dos exercícios anteriores e na revisão do código Java.
 * As regras de classificação, os cálculos e os contadores foram analisados
 * para compreender o funcionamento do sistema desenvolvido e corrigir erros.
 */


public class MenuLogisticaExercicio9 {

        private static int totalUrgente = 0;
        private static int totalPadrao = 0;
        private static int totalLeve = 0;

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            int opcao;

            do {
                System.out.println("\n=== SISTEMA INTEGRADO DE LOGÍSTICA ===");
                System.out.println("1. Converter Temperatura (Celsius -> Fahrenheit)");
                System.out.println("2. Converter Distância (Km -> Milhas)");
                System.out.println("3. Classificar Pedido por Peso");
                System.out.println("4. Exibir Relatório de Pedidos Classificados");
                System.out.println("5. Sobre o Sistema");
                System.out.println("6. Sair");
                System.out.print("Escolha uma opção (1-6): ");

                while (!scanner.hasNextInt()) {
                    System.out.println("Entrada inválida! Digite um número.");
                    scanner.next();
                    System.out.print("Escolha uma opção (1-6): ");
                }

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
                        exibirRelatorioPedidos();
                        break;

                    case 5:
                        exibirSobre();
                        break;

                    case 6:
                        System.out.println(
                                "\nEncerrando o programa de logística. Até logo!"
                        );
                        break;

                    default:
                        System.out.println(
                                "\nOpção inválida! Digite um número de 1 a 6."
                        );
                }

            } while (opcao != 6);

            scanner.close();
        }



        private static void converterTemperatura(Scanner scanner) {
            System.out.print("\nDigite a temperatura em Celsius (°C): ");

            double celsius = lerDouble(scanner);
            double fahrenheit = (celsius * 9.0 / 5.0) + 32;

            System.out.printf(
                    "-> %.2f °C equivalem a %.2f °F%n",
                    celsius, fahrenheit
            );
        }

        private static void converterDistancia(Scanner scanner) {
            System.out.print("\nDigite a distância em Quilômetros (Km): ");

            double km = lerDouble(scanner);

            if (km < 0) {
                System.out.println(
                        "Erro: A distância não pode ser negativa."
                );
                return;
            }

            double milhas = km / 1.60934;

            System.out.printf(
                    "-> %.2f Km equivalem a %.2f milhas%n",
                    km, milhas
            );
        }

        private static void classificarPedido(Scanner scanner) {
            System.out.print("\nDigite o peso do pedido (em kg): ");

            double peso = lerDouble(scanner);

            if (peso < 0) {
                System.out.println(
                        "Erro: O peso do pedido não pode ser negativo."
                );

            } else if (peso > 50.0) {
                System.out.println("-> Classificação: URGENTE");
                totalUrgente++;

            } else if (peso >= 10.0) {
                System.out.println("-> Classificação: PADRÃO");
                totalPadrao++;

            } else {
                System.out.println("-> Classificação: LEVE");
                totalLeve++;
            }
        }

        private static void exibirRelatorioPedidos() {
            System.out.println("\n--- RELATÓRIO DE PEDIDOS DO DIA ---");
            System.out.println("Pedidos URGENTES: " + totalUrgente);
            System.out.println("Pedidos PADRÃO:   " + totalPadrao);
            System.out.println("Pedidos LEVES:    " + totalLeve);

            System.out.println(
                    "Total Processado: "
                            + (totalUrgente + totalPadrao + totalLeve)
            );
        }


        private static void exibirSobre() {
            String versaoJava = System.getProperty("java.version");

            System.out.println("\n--- SOBRE O SISTEMA ---");
            System.out.println("Versão do Java em uso: " + versaoJava);

            System.out.println(
                    "Portabilidade: Este programa pode funcionar em diferentes "
                            + "sistemas operacionais porque o código Java é compilado "
                            + "para Bytecode (.class), executado pela Máquina Virtual "
                            + "Java (JVM). Assim, o mesmo programa pode ser utilizado "
                            + "sem alterações em outra máquina que possua uma JVM "
                            + "compatível."
            );
        }


        private static double lerDouble(Scanner scanner) {
            while (!scanner.hasNextDouble()) {
                System.out.println(
                        "Entrada inválida! Digite um número válido."
                );
                scanner.next();
                System.out.print("Digite novamente: ");
            }

            return scanner.nextDouble();
        }
    }


