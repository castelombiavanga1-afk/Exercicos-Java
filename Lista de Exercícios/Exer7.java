import java.util.Scanner;

public class  Exer7{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de valores
        System.out.print("Digite o valor da compra: R$ ");
        int compra = sc.nextInt();

        System.out.print("Digite o valor pago: R$ ");
        int pago = sc.nextInt();

        if (pago < compra) {
            System.out.println("Valor pago insuficiente! Faltam R$ " + (compra - pago));
        } else {
            int troco = pago - compra;
            System.out.println("\nTroco: R$ " + troco);
            System.out.println("Devolva as seguintes cédulas:");

            // Array com as cédulas disponíveis
            int[] cedulas = {100, 50, 20, 10, 5, 2, 1};

            for (int cedula : cedulas) {
                int quantidade = troco / cedula;
                if (quantidade > 0) {
                    System.out.println(quantidade + " nota(s) de R$ " + cedula);
                }
                troco %= cedula; // Atualiza o valor do troco
            }
        }

        sc.close();
    }
}

