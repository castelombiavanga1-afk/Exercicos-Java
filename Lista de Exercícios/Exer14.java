import java.util.Scanner;

public class Exer14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] contas = new int[10];
        double[] saldos = new double[10];

        System.out.println("Cadastro de contas:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o código da conta " + (i+1) + ": ");
            int codigo = sc.nextInt();

            // garantir que não haja repetição
            while (existeConta(contas, codigo, i)) {
                System.out.print("Código já existe! Digite outro: ");
                codigo = sc.nextInt();
            }
            contas[i] = codigo;

            System.out.print("Digite o saldo inicial: R$ ");
            saldos[i] = sc.nextDouble();
        }

        int opcao;
        do {
            System.out.println("\nMenu:");
            System.out.println("1 - Efetuar depósito");
            System.out.println("2 - Efetuar saque");
            System.out.println("3 - Consultar ativo bancário");
            System.out.println("4 - Finalizar programa");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Digite o código da conta: ");
                    int cod = sc.nextInt();
                    int pos = buscarConta(contas, cod);
                    if (pos == -1) {
                        System.out.println("Conta não encontrada.");
                    } else {
                        System.out.print("Digite o valor do depósito: R$ ");
                        double valor = sc.nextDouble();
                        saldos[pos] += valor;
                        System.out.println("Depósito realizado. Novo saldo: R$ " + saldos[pos]);
                    }
                }
                case 2 -> {
                    System.out.print("Digite o código da conta: ");
                    int cod = sc.nextInt();
                    int pos = buscarConta(contas, cod);
                    if (pos == -1) {
                        System.out.println("Conta não encontrada.");
                    } else {
                        System.out.print("Digite o valor do saque: R$ ");
                        double valor = sc.nextDouble();
                        if (valor > saldos[pos]) {
                            System.out.println("Saldo insuficiente!");
                        } else {
                            saldos[pos] -= valor;
                            System.out.println("Saque realizado. Novo saldo: R$ " + saldos[pos]);
                        }
                    }
                }
                case 3 -> {
                    double soma = 0;
                    for (double saldo : saldos) soma += saldo;
                    System.out.println("Ativo bancário total: R$ " + soma);
                }
                case 4 -> System.out.println("Programa finalizado!");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 4);

        sc.close();
    }

    private static boolean existeConta(int[] contas, int codigo, int limite) {
        for (int i = 0; i < limite; i++) if (contas[i] == codigo) return true;
        return false;
    }

    private static int buscarConta(int[] contas, int codigo) {
        for (int i = 0; i < contas.length; i++) if (contas[i] == codigo) return i;
        return -1;
    }
}


