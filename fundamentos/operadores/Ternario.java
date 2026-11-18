package fundamentos.operadores;

public class Ternario {
    public static void main(String[] args) {
        // Operador Ternário

        // Condição ? valor_se_for_verdadeiro : valor_se_for_falso;

        double media = 3.6;
        String resultadoParcial = media >= 5.0 ? "em recuperação" : "reprovado";
        String resultado = (media >= 7) ? "aprovado" : resultadoParcial; 
        // os parênteses na condição não são necessariamente obrigatórios
        // eu coloquei meramente por didática

        System.out.println("O aluno está " + resultado + ".");
    }
}
