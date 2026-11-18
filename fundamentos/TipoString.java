package fundamentos;

public class TipoString {
    public static void main(String[] args) {
        // String é um tipo imutável

        System.out.println("Olá, pessoal".charAt(5));
        
        String s = "Boa noite";

        System.out.println(s.concat("!!!"));
        System.out.println(s + "!!!");
        System.out.println(s.startsWith("boa")); // verifica se o valor inicia com o que foi informado [true/false] e é case sensitive
        System.out.println(s.toLowerCase().startsWith("boa")); // torna tudo minúsculo, depois verifica se o valor inicia com o que foi informado
        System.out.println(s.endsWith("noite"));
        System.out.println(s.equals("Boa noite"));
        System.out.println(s.equalsIgnoreCase("boa noite")); // ignora letra maiúscula e minúscula

        var nome = "Pedro";
        var sobrenome = "Pereira";
        var idade = 33;
        var salario = 12345.6789;

        System.out.println("Nome: " + nome + ", Sobrenome: " + sobrenome);
        System.out.printf("O senhor %s %s, de %d anos, ganha R$ %.2f", nome, sobrenome, idade, salario);
        
        String frase = String.format(
            "O senhor %s %s, de %d anos, ganha R$ %.2f", nome, sobrenome, idade, salario
        );

        System.out.println(frase);
    }
}
