import java.util.Scanner;
public class Exer2 {
    
    public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    System.out.print("Informe o Salário Minimo:");
    float salMin = scanner.nextFloat();
    System.out.print("Informe a Quantidade de Kw:");
    float kw = scanner.nextFloat();

    float valorConta = kw * salMin;
    System.out.println("O valor da conta de energia é: " + valorConta);
    scanner.close();
    }
}
