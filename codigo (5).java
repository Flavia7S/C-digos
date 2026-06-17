import java.util.Scanner;

public class Exercicio25 {
    public static void main(String[] args) {
        int qtdAlunos;
        float nota;
        float somaNotas = 0;
        int aprovados = 0;
        Scanner scan = new Scanner(System.in);

        System.out.print("Informe a quantidade de alunos da turma: ");
        qtdAlunos = scan.nextInt();
        for (int i = 1; i <= qtdAlunos; i++) {
            System.out.print("Digite a nota do " + i + "º aluno: ");
            nota = scan.nextFloat();

            somaNotas += nota;
            if (nota >= 7.0) {
                aprovados++;
            }
        } float mediaGeral = 0;
        if (qtdAlunos > 0) {
            mediaGeral = somaNotas / qtdAlunos;
        }
        System.out.println("--- RESULTADOS FINAIS ---");
        System.out.println("Média geral da turma: "+ mediaGeral);
        System.out.println("Alunos com nota maior ou igual a 7: " + aprovados);

        scan.close();
    }
}
