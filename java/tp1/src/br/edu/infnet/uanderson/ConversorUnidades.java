
package br.edu.infnet.uanderson;
public class ConversorUnidades {

    public static void main(String[] args) {
        double temperaturaCelsius = 25.0;
        int distanciaQuilometros = 100;

        double fatorKmParaMilhas = 1.60934;

        double temperaturaFahrenheit = (temperaturaCelsius * 9 / 5) + 32;
        double distanciaMilhas = distanciaQuilometros / fatorKmParaMilhas;

        System.out.println("Temperatura: " + temperaturaCelsius + "°C equivale a " + temperaturaFahrenheit + "°F");
        System.out.println("Distância: " + distanciaQuilometros + " km equivale a " + String.format("%.2f", distanciaMilhas) + " milhas");

        double referenciaTemperatura = 77.0; // Valor fixo para comparação (ex: 77°F)

        System.out.println("--- Comparação com Referência (" + referenciaTemperatura + "°F) ---");

        if (temperaturaFahrenheit > referenciaTemperatura) {
            System.out.println("O resultado calculado é MAIOR que a referência.");
        } else if (temperaturaFahrenheit < referenciaTemperatura) {
            System.out.println("O resultado calculado é MENOR que a referência.");
        } else {
            System.out.println("O resultado calculado é IGUAL à referência.");
        }


    }
}
