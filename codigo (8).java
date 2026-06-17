import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args){
      int sucessor,antecessor,num;
      Scanner leia = new Scanner(System.in);

        System.out.print("Informe um numero:");
        num=leia.nextInt();

        sucessor=num+1;
        antecessor=num-1;

        System.out.println("O sucessor de "+ num +" é "+ sucessor +" e o Antecessor é "+ antecessor);
    }
}
