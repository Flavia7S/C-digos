import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args){
        int num,dobro,triplo;
        Scanner leia=new Scanner(System.in);

        System.out. print("Iforme um numero:");
        num=leia.nextInt();

        dobro=num*2;
        triplo=num*3;

        System.out.println("O triplo é "+triplo+" e o dobro é "+ dobro);

    }
}
