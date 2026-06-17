import java.util.Scanner;

public class Exercicio09 {

    public static void main (String[] args){

        int num;
        Scanner leia=new Scanner(System.in);

        System.out.print("informe um numero:");
        num=leia.nextInt();

        num=num/2;

        if (num%2==0){

            System.out.print("È par");
        }else {
            System.out.println("É impar");
        }
    }
}
