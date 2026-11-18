package fundamentos;

public class PrimitivoVsObjeto {
    public static void main(String[] args) {
        // String é uma classe, 's' é um objeto criado a partir da classe
        String s = "texto";

        // Pode-se então criar desse modo
        String r = new String("outro texto");

        // Wrapper: é a versão objeto dos tipos primitivos
        int a = 23;
        System.out.println(a);
    }
}
