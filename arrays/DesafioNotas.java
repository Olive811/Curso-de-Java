package arrays;

import java.util.Scanner;

public class DesafioNotas {
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);

        System.out.print("Quantas notas serão: ");
        int numeroDeNotas = entrada.nextInt();

        double[] notasAluno = new double[numeroDeNotas];

        double total = 0;
        for (int i = 0; i < notasAluno.length; i++) {
            System.out.printf("Digite a %dº nota: ", i + 1);
            
            notasAluno[i] = entrada.nextDouble();
            total += notasAluno[i];
        }

        System.out.println();

        double mediaAluno = total / notasAluno.length;

        int i = 1;
        for (double notaAluno : notasAluno) {
            System.out.printf("%dº nota: %.1f \n", i, notaAluno);
            i++;
        }

        System.out.printf("Média: %.1f", mediaAluno);

        entrada.close();
    }
}
