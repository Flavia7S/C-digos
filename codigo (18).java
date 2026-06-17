import java.util.Scanner;

public class Exercicio13 {
    public static  void main(String[] args){

        int idade;
        Scanner scan = new Scanner(System.in);

        System.out.print("Informe a sua idade :");
        idade = scan.nextInt();

        if (idade>=16){
            System.out.println("Voce ja pode votar");
        }else{
            System.out.println("Voce é menor de idade,não pode votar");
        }
        scan.close();
    }
}
