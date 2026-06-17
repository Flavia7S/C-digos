import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args){

        double salario,vendas,salarioB;
        Scanner scan = new Scanner(System.in);

         System.out.print("Informe o seu salario:");
         salario=scan.nextDouble();
         System.out.print("Quantos você vendeu esse mes:");
         vendas=scan.nextDouble();

        if (vendas>5000){

            salarioB = salario + (salario*0.08);

            System.out.println("Parabens,voce recebeu um bonus de 8%");
            System.out.println( "Voce ira receber R$"+salarioB+" este mes");
        }else {

            salarioB = salario + (salario*0.03);

            System.out.println("Parabens,voce recebeu um bonus de 3%");
            System.out.println( "Voce ira receber R$"+salarioB+" este mes");
        }
        scan.close();
    }
}
