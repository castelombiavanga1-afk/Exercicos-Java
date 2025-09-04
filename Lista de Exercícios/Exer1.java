import java.util.Scanner;

public class Exer1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o número de horas trabalhadas: ");
        int Nhoras = scanner.nextInt();
        System.out.println("Digite o valor da Hora Trabalhada: ");
        float Vhora = scanner.nextFloat();
        float salariototal=(Nhoras * Vhora) -(Nhoras * Vhora / 0.30f);

        System.out.printf("O salário total é: R$ %.2f%n", salariototal);
        scanner.close();
    }
}