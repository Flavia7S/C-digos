import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args){

        int n1,n2,soma;
        Scanner leia = new Scanner(System.in);

        System.out.print("Informe um numero:");
        n1=leia.nextInt();
        System.out.print("Informe o segundo numero:");
        n2= leia.nextInt();

        soma=n1+n2;

        System.out.printf("A soma dos dois numeros é "+ soma);
    }
}
