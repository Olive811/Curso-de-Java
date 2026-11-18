package fundamentos;

import java.util.Scanner;

public class Console {
    public static void main(String[] args) {
        System.out.print("Bom");
        System.out.print(" dia!\n");

        System.out.println("Bom");
        System.out.println(" dia!");

        System.out.format("Megasena: %d %d %d %d %d %d", 
                                    2, 7, 15, 25, 32, 58);

        System.out.printf("\nSalário: %.1f\n\n", 1234.56);

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o seu nome: ");
        String nome = entrada.nextLine();

        System.out.print("Digite o seu sobrenome: ");
        String sobrenome = entrada.nextLine();

        System.out.print("Digite a sua idade: ");
        int idade = entrada.nextInt();

        System.out.printf("Seu nome é %s %s e você tem %d anos.", 
                            nome, sobrenome, idade);

        entrada.close(); // quando o Scanner é usado, ele é aberto e, portanto, deve ser fechado, para evitar o consumo de recursos.
    }
}
