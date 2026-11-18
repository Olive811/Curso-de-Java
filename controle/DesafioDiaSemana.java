package controle;

import java.util.Scanner;

public class DesafioDiaSemana {
    public static void main(String[] args) {
        // Digitar um dia (e.g. Domingo) 
        // e ele vai retornar um número (e.g. Terça -> 3)

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o dia: ");
        String diaDaSemana = entrada.next();
        String diaDaSemanaMin = diaDaSemana.toLowerCase();

        // System.out.println(diaDaSemana.toLowerCase());

        if (diaDaSemanaMin.equals("domingo")) {
            System.out.println(1);
        } else if (diaDaSemanaMin.equals("segunda") || diaDaSemanaMin.equals("segunda-feira")) {
            System.out.println(2);
        } else if (diaDaSemanaMin.equals("terça") || diaDaSemanaMin.equals("terça-feira")) {
            System.out.println(3);
        } else if (diaDaSemanaMin.equals("quarta") || diaDaSemanaMin.equals("quarta-feira")) {
            System.out.println(4);
        } else if (diaDaSemanaMin.equals("quinta") || diaDaSemanaMin.equals("quinta-feira")) {
            System.out.println(5);
        } else if (diaDaSemanaMin.equals("sexta") || diaDaSemanaMin.equals("sexta-feira")) {
            System.out.println(6);
        } else if (diaDaSemanaMin.equals("sábado")) {
            System.out.println(7);
        } else {
            System.out.println("Desconhecido");
        }

        entrada.close();
    }
}
