import java.util.Scanner;

public class Exercicio10 {
    public static void main (String[] args){
        int media;
        Scanner leia=new Scanner(System.in);

        System.out.print("informe a media:");
        media=leia.nextInt();

        if (media>=7){

            System.out.print("Aprovado");
        }else {
            System.out.println("Reprovado");
        }
    }
}
