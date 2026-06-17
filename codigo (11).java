import java.util.Scanner;

public class Exercicio06 {
    public static void main (String[] args){
        int n1,n2, media;
        Scanner leia= new Scanner(System.in);

        System.out.print("Informe a primeira nota do aluno:");
        n1=leia.nextInt();

        System.out.print("Informe a segunda nota:");
        n2=leia.nextInt();

        media=(n1+n2)/2;

            System.out.println("A media do aluno é "+ media);
    }
}
