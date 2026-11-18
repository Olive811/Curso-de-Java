package lambdas;

import java.util.function.BinaryOperator;

public class CalculoMain3 {
    public static void main(String[] args) {
        // usando interfaces funcionais do java

        // para tipos genéricos, só se pode usar classes
        // double [não funciona, é tipo primitivo]
        // Double [funciona, é uma classe wrapper para double]

        BinaryOperator<Double> calc = (x, y) -> {
            return x + y;
        };

        // so lembrando que como é do tipo double
        // então os números devem ter ponto
        // 2 [não funciona, é int]
        // 2.0 [funciona, agora é double]

        System.out.println(calc.apply(2.0, 8.0));

        BinaryOperator<Integer> calc2 = (x, y) -> {
            return x + y;
        };
        System.out.println(calc2.apply(5, 13));

        calc = (x, y) -> x * y;

        System.out.println(calc.apply(3.0, 5.0));
    }
}
