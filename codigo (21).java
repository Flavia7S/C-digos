import java.util.Scanner;
//16. Situação da temperatura
//Leia uma temperatura em graus Celsius e informe:
//•	“Frio”, se for menor que 18;
//•	“Agradável”, se estiver entre 18 e 27;
//•	“Quente”, se for maior que 27.
public class Exercicio16 {
    public static void main(String[] args){
        int temperatura;
        Scanner scan = new Scanner(System.in);

        System.out.print("Informe a temperatura:");
        temperatura= scan.nextInt();

        if (temperatura < 18){
            System.out.println("Esta frio");
        } else if ((temperatura >= 18) && (temperatura <= 27)) {
            System.out.println("Esta uma temperatura agradavel");
        }else {
            System.out.println("Esta quente");
        }
        scan.close();
    }
}
