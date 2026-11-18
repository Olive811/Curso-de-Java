package fundamentos;

public class AreaCircunferencia {
    public static void main(String[] args) {
        // variáveis e constantes
        
        double raio = 3.4; // tipo nome_da_variável recebe valor
        final double pi = 3.14159; // final indica que o valor não pode ser alterado, ou seja, é uma constante

        double area = pi * raio * raio;

        System.out.println(area);

        raio = 10;
        area = pi * raio * raio;

        System.out.println("Área = " + area + " m²");
    }
}
