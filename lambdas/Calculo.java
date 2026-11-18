package lambdas;

@FunctionalInterface // isso força que só se tenha um único método
public interface Calculo {
    // não precisa do abstract
    public abstract double executar(double a, double b);

    // qualquer função a mais dará erro, por causa do @FunctionalInterface
    // mas se não tivesse, qualquer outra função já tiraria a característica
    // de interface funcional dessa interface

    // ainda assim, é possivel ter outros métodos
    default String legal(){
        // esse método não é abstrato
        return "Legal!";
    }

    static String muitoLegal() {
        // também não é abstrato
        return "Muito Legal!";
    }
}
