package controle;

import java.util.Scanner;

public class DesafioWhile {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int i = 0;
        double nota;
        double total = 0;

        do {
            System.out.printf("Diga a %dº nota: ", i+1);
            nota = entrada.nextFloat();
            
            if (nota > 10) {
                System.out.println("Nota inválida. Digite novamente.");
                continue;
            }

            total += nota;

            i++;
        } while (!(nota < 0));

        i--; // quando se digita '-1', o i aumenta 1
        total -= nota; // pois a última nota é para escape e não conta

        double media = total / i;

        System.out.printf("Total: %.2f", total);
        System.out.println("\nNº de notas: " + i);
        System.out.printf("Média: %.2f", media);

        entrada.close();
    }
}
