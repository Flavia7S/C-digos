import java.util.Scanner;

//19. Login simples
//Leia um nome de usuário e uma senha. Considere corretos:
//•	usuário: admin
//•	senha: 1234
//Informe se o acesso foi permitido ou negado.
public class Exercicio19 {
    public static void main(String[] args){

        String senha,usuario;
        Scanner scan = new Scanner(System.in);

        System.out.print("Informe seu usuario:");
        usuario=scan.next();
        System.out.print("Informe sua senha:");
        senha=scan.next();

        if (usuario.equals("admin") && senha.equals("1234")) {
            System.out.println("Acesso liberado");
        } else {
            System.out.println("Acesso negado");
        }

        scan.close();
    }

}
