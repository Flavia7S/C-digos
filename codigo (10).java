import java.util.Scanner;

//5. Idade em meses
//Leia a idade de uma pessoa em anos e mostre essa idade em meses.
public class Exercicio05 {
    public static void main(String[] args){
        int idade;
        Scanner leia=new Scanner(System.in);

        System.out.print("Iforme sua idade :");
        idade=leia.nextInt();

        idade=idade*12;

        System.out.println("Voce tem "+idade+" meses de vida");
    }

}
