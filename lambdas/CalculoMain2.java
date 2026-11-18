package lambdas;

public class CalculoMain2 {
    public static void main(String[] args) {
        Calculo calc = (x, y) -> {
            // essa função não tem nome, por isso é chamada de
            // "anônima" (ou Lambda), ela exige diretamente os
            // parâmetros e define um retorno
            // mesmo que eu não especifique o nome, o java consegue
            // reconhecer que é uma referência à função executar(),
            // já que ela é a única que possui 2 parâmetros, e como
            // esses dois parâmetros são do tipo double, então nesse
            // caso, os valores devem ser do mesmo tipo
            return x + y;
        };

        System.out.println(calc.executar(2, 8));

        calc = (x, y) -> x * y; // sim, sem return, pois o java infere quando não precisa de um bloco de código

        System.out.println(calc.legal());
        System.out.println(Calculo.muitoLegal());
    }
}
