import java.util.Scanner;

public class Exercicio20 {
    public static void main(String[] args) {

        double ingressos, desconto,qtdIngressos;
        Scanner scan = new Scanner(System.in);

        System.out.print("Quantos ingressos deseja comprar:");
        qtdIngressos= scan.nextInt();

        ingressos= qtdIngressos*15;

        if (qtdIngressos>5){

            desconto = ingressos - (ingressos * 0.15);

            System.out.println("Parabens,voce recebeu um desconto de 15%");
            System.out.println( "O valor total é "+ desconto);
        }else {
            System.out.println( "O valor total é "+ ingressos);
        }
        scan.close();
    }
}
