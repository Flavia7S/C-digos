import java.util.Scanner;

import static javax.management.Query.and;

//15. Maior entre três números
//Leia três números e informe qual é o maior deles.
public class Exercicio15 {

    public static void main(String[] args){

        int n1,n2,n3;
        Scanner leia = new Scanner(System.in);

        System.out.print("informe um numero:");
        n1=leia.nextInt();
        System.out.print("informe um numero:");
        n2=leia.nextInt();
        System.out.print("informe um numero:");
        n3=leia.nextInt();

        if (n1 > n2 && n1 > n3) {
            System.out.println("O maior número é: " + n1);
        } else if (n2 > n1 && n2 > n3) {
            System.out.println("O maior número é: " + n2);
        } else {
            System.out.println("O maior número é: " + n3);
        }



    }
}


