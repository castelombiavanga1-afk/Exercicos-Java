import java.util.Scanner;

public class Exer10{
    
    // Função para verificar se um número é primo
    public static boolean ehPrimo(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int quantidadePrimos = 0;

        System.out.println("Digite 10 números inteiros:");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Número " + i + ": ");
            int numero = sc.nextInt();

            if (ehPrimo(numero)) {
                quantidadePrimos++;
            }
        }

        System.out.println("\nQuantidade de números primos digitados: " + quantidadePrimos);

        sc.close();
    }
}

