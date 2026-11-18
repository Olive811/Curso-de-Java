package fundamentos.operadores;

public class DesafioAritmeticos {
    public static void main(String[] args) {
        int a = 6 * (3 + 2);
        int b = 3 * 2;
        double c = Math.pow(a, 2) / b;

        double d = ((1 - 5) * (2 - 7)) / 2;
        double e = Math.pow(d, 2);

        double f = Math.pow((c - e), 3);

        double g = f / Math.pow(10, 3);

        System.out.println(g);
    }
}
