import java.util.Scanner;

public class Exercicio14 {

    public static void main(String[] args){

        double valorCompra;
        Scanner scan = new Scanner(System.in);

        System.out.print("informe o valor da compra:");
        valorCompra= scan.nextDouble();

        if (valorCompra>100){

            valorCompra=valorCompra-(valorCompra*10)/100;

            System.out.println("Voce ganhou desconto de 10%,o valor final é "+valorCompra);
        } else{
            System.out.println("O valor da final da compra é "+valorCompra);
        }

        scan.close();
    }
}
