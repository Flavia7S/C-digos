import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args){

        int num1,num2,num3,resultado;
        Scanner leia=new Scanner(System.in);

        System.out.print("informe um numero:");
        num1=leia.nextInt();
        System.out.print("informe um numero:");
        num2=leia.nextInt();
        System.out.print("informe um numero:");
        num3=leia.nextInt();

        resultado=num1*num2*num3;

        System.out.println("O resultado da multiplicação desses numeros é "+resultado);

    }
}
