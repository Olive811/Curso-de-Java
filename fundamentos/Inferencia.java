package fundamentos;

public class Inferencia {
    public static void main(String[] args) {
        double a = 4.5;

        System.out.println(a);

        // o java pode inferir o tipo da variável
        // mas uma vez que ela foi inferida com um tipo
        // ela será daquele tipo até o fim
        // por exemplo, se a variável for inferida como int, ela será int
        // até o fim e caso seja reatribuido o valor com outro tipo, 
        // vai dar erro.

        var b = 4;
        var c = "Texto qualquer";

        System.out.println(b);
        System.out.println(c);

        // é possível somente declarar a variável e só depois
        // atribuir um valor, porém, o mesmo não pode ser feito via
        // inferência

        double d; // variável declarada
        d = 123.65; // variável inicializada

        System.out.println(d); // foi usada
    }
}
