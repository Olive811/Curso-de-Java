package fundamentos;

public class NotacaoPonto {
    public static void main(String[] args) {
        // double a = 2.3;
        String s = "Bom dia X"; // note que String não é um tipo primitivo e começa com letra maiúscula

        System.out.println(s);

        String s_maiusculo = s.toUpperCase();

        System.out.println(s_maiusculo);

        System.out.println(s.replace("X", "Senhora"));

        String s_concatenado = s.concat("!!!");

        System.out.println(s_concatenado);

        String y = "Bom dia Y" // é possível quebrar linhas
            .replace("Y", "Gabriel") // desde que se faça da maneira
            .toUpperCase()
            .concat("!!!"); // correta.

        System.out.println(y);

        // tipos primitivos não tem operador "."
        int a = 3;
        System.out.println(a);
    }
}
