import java.util.Scanner;
public class Exer5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int i;
        int j;
        float media;
         int soma=0;
                    int soma2=0;
                    int soma3=0;
        float [] altutras= new float[11];
        float [] peso= new float[11];
        int [] idade= new int[11];
        int [] time= new int[5];
        int contador=0;
        int contador2=0;
        for(i=0;i<5;i++){
            System.out.println("Digite os dados dos atletas do time "+(i+1)+":");
            for(j=0;j<11;j++){
                System.out.print("Digite a altura do atleta "+(j+1)+": ");
                altutras[j]= scanner.nextFloat();
                System.out.print("Digite o peso do atleta "+(j+1)+": ");
                peso[j]= scanner.nextFloat();
                System.out.print("Digite a idade do atleta "+(j+1)+": ");
                idade[j]= scanner.nextInt();
                if(idade[j]<18){
                    contador++;
                }
            }
            System.out.println("O "+(i+1)+"º time tem "+contador+" atletas menores de 18 anos.");
            soma = 0;
            soma2 = 0;
            soma3 = 0;
            for(int k=0;k<11;k++){
                soma+=idade[k];
                soma2+=peso[k];
                soma3+=altutras[k];
                if(peso[k]>80){
                    contador2++;
                }
            }
            media = soma/11.0f;
            System.out.println("A média de idade do "+(i+1)+"º time é: "+media);
            float media3 = soma3/11.0f;
            System.out.println("A média de altura do "+(i+1)+"º time é: "+media3);
            float media2 = 11+(contador2/100.0f);
            System.out.println("A porcentagem de atletas acima de 80kg do "+(i+1)+"º time é: "+media2+"%");
        }
    }
}
