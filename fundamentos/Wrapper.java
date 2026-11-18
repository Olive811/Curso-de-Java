package fundamentos;

// import java.util.Scanner;

public class Wrapper {
    public static void main(String[] args) {
        
        // Scanner entrada = new Scanner(System.in);
        
        // byte
        Byte b = 1;
        Short s = 1000;
        Integer i = 10000; // Sim, o int vira Integer, ele é diferente mesmo
        Long l = 10000000L;

        System.out.println(b.byteValue());
        System.out.println(s.toString());
        System.out.println(i * 3);
        System.out.println(l / 5);

        // booleano
        Boolean bo = Boolean.parseBoolean("true");

        System.out.println(bo);
        System.out.println(bo.toString().toUpperCase());

        // caractere
        Character c = '$'; // Sim, o char vira Character

        System.out.println(c.charValue());

        // número flutuante
        Float f = 123.9f;
        Double d = 1234.568;

        System.out.println(f.isInfinite());
        System.out.println(d.intValue());
    }
}
