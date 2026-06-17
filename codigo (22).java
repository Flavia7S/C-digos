import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args){
        float soma,media,nota;
        Scanner scan = new Scanner(System.in);

        soma = 0;

        for ( int i = 0; i < 3; i++){
            System.out.print("Informe a nota:");
            nota = scan.nextInt();

            soma = soma + nota;
        }
        media = soma /3;

        if (media >=7){
            System.out.println("Sua media foi "+ media +",Aprovado");
        } else if ((media >= 5) && (media< 7)) {
            System.out.println("Sua media foi "+ media +",Recuperção");
        }else {
            System.out.println("Sua media foi "+ media + ",Reprovado");
        }
    }

}
