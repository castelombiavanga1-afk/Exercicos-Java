import java.util.*;

public class Exer12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v1 = new int[10];
        int[] v2 = new int[10];

        System.out.println("Digite 10 números para o primeiro vetor:");
        for (int i = 0; i < 10; i++) v1[i] = sc.nextInt();

        System.out.println("Digite 10 números para o segundo vetor:");
        for (int i = 0; i < 10; i++) v2[i] = sc.nextInt();

        List<Integer> resultado = new ArrayList<>();

        // Números de v1 que não estão em v2
        for (int num : v1) {
            if (!contains(v2, num)) resultado.add(num);
        }
        // Números de v2 que não estão em v1
        for (int num : v2) {
            if (!contains(v1, num)) resultado.add(num);
        }

        System.out.println("Vetor dos números não comuns: " + resultado);
        sc.close();
    }

    private static boolean contains(int[] vetor, int valor) {
        for (int num : vetor) if (num == valor) return true;
        return false;
    }
}
