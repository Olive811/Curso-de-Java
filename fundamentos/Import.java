package fundamentos;

import java.util.Date;

public class Import {
    public static void main(String[] args) {
        java.lang.String bn = "Boa noite!"; // não precisa mostrar o caminho completo, mas se eu quiser, eu posso
        System.out.println(bn);

        String s = "Bom dia!";
        System.out.println(s);

        Date d = new Date();
        System.out.println(d);
    }
}
