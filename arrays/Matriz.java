package arrays;

import java.util.Scanner;

public class Matriz {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Número de alunos: ");
        int numeroDeAlunos = entrada.nextInt();

        System.out.print("Número de notas por aluno: ");
        int numeroDeNotasPorAluno = entrada.nextInt();

        System.out.println("= = = = = = = = = = = = = = = = = = = =");

        double[][] notasDaTurma = 
                        new double[numeroDeAlunos][numeroDeNotasPorAluno];

        double totalTurma = 0;
        for (int i = 0; i < notasDaTurma.length; i++) {
            for (int j = 0; j < notasDaTurma[i].length; j++) {
                System.out.printf("Informe a %dº nota do %dº aluno: ", j+1, i+1);
                notasDaTurma[i][j] = entrada.nextDouble();
                totalTurma += notasDaTurma[i][j];
            }

            System.out.println("= = = = = = = = = = = = = = = = = = = =");
        }

        double mediaTurma = 
                    totalTurma / (numeroDeAlunos * numeroDeNotasPorAluno);
        
        System.out.printf("Media da turma: %.2f", mediaTurma);

        entrada.close();
    }
}
