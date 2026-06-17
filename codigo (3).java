import java.util.Scanner;

public class Exercicio23 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num;
        int soma =0;

        System.out.print("Informe um número: ");
        num = scan.nextInt();

        for (int i = 1; i <= num; i++) {
            soma = soma + i;
        }
        System.out.println("A soma dos números de 1 até " + num + " é: " + soma);

        scan.close();
    }
}