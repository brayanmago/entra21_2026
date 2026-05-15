import java.util.Scanner;

public class CalculadoraMedia {

    // Método para calcular a média de três números
    private static double calcularMedia(double a, double b, double c) {
        return (a + b + c) / 3; //sfdgsdf
    }
// oi
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Cálculo da Média de Três Números ===");

        // Entrada dos valores
        double primeiroNumero = lerNumero(scanner, "Digite o primeiro número: ");
        double segundoNumero = lerNumero(scanner, "Digite o segundo número: ");
        double terceiroNumero = lerNumero(scanner, "Digite o terceiro número: ");

        // Cálculo
        double media = calcularMedia(primeiroNumero, segundoNumero, terceiroNumero);

        // Saída
        System.out.printf("A média dos números %.2f, %.2f e %.2f é: %.2f%n",
                primeiroNumero, segundoNumero, terceiroNumero, media);

        scanner.close();
    }

    // Método auxiliar para ler um número com mensagem
    private static double lerNumero(Scanner scanner, String mensagem) {
        System.out.print(mensagem);
        return scanner.nextDouble();
    }
}
