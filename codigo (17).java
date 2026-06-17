import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args){
        int num;
        Scanner leia = new Scanner(System.in);

        System.out.print("informe um numero:");
        num=leia.nextInt();
        if (num<0) {
            System.out.printf("O " +num+" é negativo");
            if (num==0){
                System.out.printf("O " +num+"é igual a zero");
            }
        }else{
            System.out.printf("O "+num+" é positivo");
        }
    }
}
