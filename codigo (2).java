import java.util.Scanner;

//22. Contagem de 1 até N
//Leia um número inteiro positivo e mostre a contagem de 1 até esse número.
public class Exercicio22 {
    public static void main(String[] args){
        int num;
        Scanner scan = new Scanner(System.in);

        System.out.print("Informe um numero:");
        num = scan.nextInt();

        for ( int i = 0; i <=num; i++){
            System.out.println(i);
        }
    }
}
