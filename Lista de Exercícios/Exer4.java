import java.util.Scanner;    
public class Exer4 {
    public static void main(String[] args) {
        int codigo, quantidade;
        int preco=0;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o codigo do produto: ");
        codigo = scanner.nextInt();
        System.out.print("Digite a quantidade: ");
        quantidade = scanner.nextInt();
        if(codigo>=1 || codigo<=10){
             preco= 10*quantidade;
             System.out.println("O preco unitario é: R$ 10");

        
          
        } 
        else if(codigo>=11 || codigo<=20){
             preco= 15*quantidade;
              System.out.println("O preco unitario é: R$ 15");

        } 
        else if(codigo>=21 || codigo<=30){
             preco= 20*quantidade;
              System.out.println("O preco unitario é: R$ 20");

        } 
        else if(codigo>=31 || codigo<=40){
             preco= 30*quantidade;
              System.out.println("O preco unitario é: R$ 30");

        } 
        else{
            System.out.println("Codigo invalido");
        }
        if( preco<=250){
            float desconto= preco*0.05f;
            float precototal= preco-desconto;
            System.out.println("O preço total com desconto é: R$ "+precototal);
        }
        else if(preco>250 && preco<=500){
            float desconto= preco*0.10f;
            float precototal= preco-desconto;
            System.out.println("O preço total com desconto é: R$ "+precototal);
        }
        else if(preco>500){
            float desconto= preco*0.15f;
            float precototal= preco-desconto;
            System.out.println("O preço total com desconto é: R$ "+precototal);
        }
    }
    
}
