import java.util.Scanner;

public class Exer3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float maior = 0;
        float menor = 0;
        float soma = 0;
        System.out.print("Informe o primeiro lado: ");
        float lado1 = scanner.nextFloat();
        System.out.print("Informe o segundo lado: ");
        float lado2 = scanner.nextFloat();
        System.out.print("Informe o terceiro lado: ");
        float lado3 = scanner.nextFloat();

        if (lado1 == lado2 && lado2 == lado3) {
            System.out.println("O triângulo é Equilátero.");
        } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
            System.out.println("O triângulo é Isósceles.");
        } else {
            System.out.println("O triângulo é Escaleno.");
        }
        maior = lado1;
        if (lado2 > maior) {
            maior = lado2;
        }
        if (lado3 > maior) {
            maior = lado3;
        }
        menor = lado1;
        if (lado2 < menor) {
            menor = lado2;
        }
        if (lado3 < menor) {
            menor = lado3;
        }
        if (maior == lado1) {
            soma = lado2 * lado2 + lado3 * lado3;
        } else if (maior == lado2) {
            soma = lado1 * lado1 + lado3 * lado3;

        } else {
            soma = lado1 * lado1 + lado2 * lado2;

        }
        if (maior * maior == soma) {
            System.out.println("O triângulo quanto ao Angulo é Retângulo.");
        } else if (maior * maior > soma) {
            System.out.println("O triângulo quanto ao Angulo é Obtusângulo.");
        } else {
            System.out.println("O triângulo quanto ao Angulo é Acutângulo.");
        }
        scanner.close();
    }
}
