import java.util.*;

public class Excer13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v1 = new int[10];
        int[] v2 = new int[5];

        System.out.println("Digite 10 números para o primeiro vetor:");
        for (int i = 0; i < 10; i++) v1[i] = sc.nextInt();

        System.out.println("Digite 5 números para o segundo vetor:");
        for (int i = 0; i < 5; i++) v2[i] = sc.nextInt();

        List<Integer> resultPar = new ArrayList<>();
        List<Integer> resultImpar = new ArrayList<>();

        for (int num : v1) {
            if (num % 2 == 0) {
                for (int n : v2) resultPar.add(num + n);
            } else {
                int divisores = 0;
                for (int n : v2) if (num % n == 0) divisores++;
                resultImpar.add(divisores);
            }
        }

        System.out.println("Vetor resultante (pares somados): " + resultPar);
        System.out.println("Vetor resultante (ímpares divisores): " + resultImpar);

        sc.close();
    }
}

