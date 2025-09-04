import java.util.Scanner;

public class Exer11{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contadorLinhas = 0;

        while (true) {
            System.out.print("Digite um número (0 ou negativo para sair): ");
            int num = sc.nextInt();

            if (num <= 0) {
                System.out.println("\nPrograma finalizado!");
                break;
            }

            // Reimprime o cabeçalho a cada 20 linhas
            if (contadorLinhas % 20 == 0) {
                System.out.printf("%-10s %-15s %-15s%n", "Valor", "Cubo", "Raiz Quadrada");
                System.out.println("--------------------------------------------------");
            }

            double cubo = Math.pow(num, 3);
            double raiz = Math.sqrt(num);

            System.out.printf("%-10d %-15.2f %-15.4f%n", num, cubo, raiz);

            contadorLinhas++;
        }

        sc.close();
    }
}

