import java.util.Scanner;

public class Exer8 {
    
    // Método para calcular o fatorial de um número
    public static long fatorial(int n) {
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o primeiro número: ");
        int num1 = sc.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = sc.nextInt();

        // Encontrar limites do intervalo
        int menor = Math.min(num1, num2);
        int maior = Math.max(num1, num2);

        System.out.println("\nFatoriais no intervalo de " + menor + " até " + maior + ":");

        // Calcular e mostrar fatoriais no intervalo
        for (int i = menor; i <= maior; i++) {
            System.out.println(i + "! = " + fatorial(i));
        }

        sc.close();
    }
}
