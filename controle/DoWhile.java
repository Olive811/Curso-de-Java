package controle;

import java.util.Scanner;

public class DoWhile {
    public static void main(String[] args) {
        // no do...while, a sentença executa definitivamente, pelo meos uma vez

        Scanner entrada = new Scanner(System.in);

        String texto = "";

        do {
            System.out.print("Você precisa digitar as palavras máginas... \n");
            System.out.print("Quer sair? ");

            texto = entrada.nextLine();
        } while (!texto.equalsIgnoreCase("por favor"));

        System.out.println("Obrigado!");

        entrada.close();
    }
}
