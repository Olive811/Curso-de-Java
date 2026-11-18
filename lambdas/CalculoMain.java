package lambdas;

public class CalculoMain {
    public static void main(String[] args) {
        Calculo soma = new Somar();
        Calculo multiplicacao = new Multiplicar();
        
        System.out.println(soma.executar(2, 3));
        System.out.println(multiplicacao.executar(2, 3));
    }
}
