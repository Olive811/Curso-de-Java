package fundamentos;

import java.util.Scanner;

public class DesafioCalculadora {
    public static void main(String[] args) {
        // Ler o primeiro número do usuário
        // Ler o segundo número do usuário
        // + - * / %

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite a operação: ");
        System.out.println("[+] Soma");
        System.out.println("[-] Subtração");
        System.out.println("[*] Multiplicação");
        System.out.println("[/] Divisão");
        System.out.println("[%] Resto de divisão");
        System.out.print("\nOpção desejada: ");
        String operadorEscolhido = entrada.next();

        double a, b;

        System.out.print("Primeiro valor: ");
        a = entrada.nextDouble();

        System.out.print("Segundo valor: ");
        b = entrada.nextDouble();

        double operacao = (operadorEscolhido.equals("+")) ? (a + b) 
                        : (operadorEscolhido.equals("-")) ? (a - b)
                        : (operadorEscolhido.equals("*")) ? (a * b)
                        : (operadorEscolhido.equals("/")) ? (a / b)
                        : (operadorEscolhido.equals("%")) ? (a % b) 
                        : Double.NaN;

        System.out.println(operacao);
        
        entrada.close();
    }
}
