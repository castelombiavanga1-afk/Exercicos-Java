import java.util.Scanner;

public class    Exer9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int num = sc.nextInt();

        boolean primo = true;

        if (num <= 1) {
            primo = false; // 0, 1 e negativos não são primos
        } else {
            for (int i = 2; i <= Math.sqrt(num); i++) { 
                if (num % i == 0) {
                    primo = false;
                    break;
                }
            }
        }

        if (primo) {
            System.out.println(num + " é um número primo.");
        } else {
            System.out.println(num + " NÃO é um número primo.");
        }

        sc.close();
    }
}

