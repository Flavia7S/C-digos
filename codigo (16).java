import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args){

        int n1,n2;
        Scanner leia = new Scanner(System.in);

        System.out.print("informe um numero:");
        n1=leia.nextInt();
        System.out.print("informe um numero:");
        n2=leia.nextInt();
        if (n1>n2) {
            System.out.printf("O " +n1+"é o maior numero");
        }else{
            System.out.printf("O "+n2+" é o maior numero");
        }
    }
}


