package fundamentos;

import java.util.Scanner;

public class DesafioConversão {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Digite o seu primeiro salário: R$ ");
        String primeiro_salario_str = entrada.nextLine();
        double primeiro_salario = Double.parseDouble(primeiro_salario_str.replace(",", "."));

        System.out.print("Digite o seu segundo salário: R$ ");
        String segundo_salario_str = entrada.nextLine();
        double segundo_salario = Double.parseDouble(segundo_salario_str.replace(",", "."));

        System.out.print("Digite o seu terceiro salário: R$ ");
        String terceiro_salario_str = entrada.nextLine();
        double terceiro_salario = Double.parseDouble(terceiro_salario_str.replace(",", "."));

        double mediaSalario = (primeiro_salario + segundo_salario + terceiro_salario) / 3;

        System.out.printf("A média desses três salaŕio foi: R$ %.2f", mediaSalario);

        entrada.close();
    }
}
