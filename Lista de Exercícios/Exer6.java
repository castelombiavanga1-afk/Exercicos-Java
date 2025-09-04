import java.util.Scanner;
public class Exer6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float numero;
        float fatorial=1;
        System.out.print("Digite um número para calcular o fatorial: ");
        numero = scanner.nextFloat();
        for(int i=1; i<=numero; i++){
            fatorial *= i;
        }
        System.out.println("O fatorial de "+numero+" é: "+fatorial);
    }
}
