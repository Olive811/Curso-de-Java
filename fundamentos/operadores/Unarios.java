package fundamentos.operadores;

public class Unarios {
    public static void main(String[] args) {
        
        int a = 1;
        int b = 2;

        // operadores unários pós-fixados (mais comuns)
        a++; // a = a + 1
        a--; // a = a - 1

        // operadores unários pré-fixados (menos comuns)
        ++a; // a = a + 1
        --a; // a = a - 1

        System.out.println(++a == b--);
        System.out.println(a == b);
    }
}