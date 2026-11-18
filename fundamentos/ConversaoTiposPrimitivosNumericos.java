package fundamentos;

public class ConversaoTiposPrimitivosNumericos {
    public static void main(String[] args){
        double a = 1;

        System.out.println(a); // conversão implícita

        // isso aqui é uma conversão explícita
        float b = (float) 1.021545135; // conversao explícita: CAST

        System.out.println(b);

        int c = 4;
        // byte d = c; // nesse caso, como o número é pequeno, não precisa ser explícito
    }
}