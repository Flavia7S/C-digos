import java.util.Scanner;

//8. Preço com aumento
//Leia o preço de um produto e calcule o novo valor com aumento de 10%.
public class Exercicio08 {
    public static void main (String[] args){
        int valorFinal,valor;
        Scanner leia=new Scanner(System.in);

        System.out.print("informe um numero:");
        valor=leia.nextInt();

        valorFinal=valor+(valor/10);

        System.out.println("O valor final da compra é "+valorFinal);
    }
}
