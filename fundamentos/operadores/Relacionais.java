package fundamentos.operadores;

public class Relacionais {
    public static void main(String[] args) {

        int a = 97;
        int b = 'a'; // cada caractere tem um número associado

        System.out.println(a == b); // true
        System.out.println(3 > 4); // false
        System.out.println(3 >= 3); // true
        System.out.println(30 <= 7); // false
        System.out.println(30 != 7); // true

        double nota = 7.3;
        boolean bomComportamento = true;
        boolean passouPorMedia = nota >= 7;
        boolean temDesconto = bomComportamento && passouPorMedia;

        System.out.println("Tem desconto? " + temDesconto);
    }
}
