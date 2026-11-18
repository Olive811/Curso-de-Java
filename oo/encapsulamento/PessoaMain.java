package oo.encapsulamento;

public class PessoaMain {
    public static void main(String[] args) {
        
        Pessoa p1 = new Pessoa(25, "Gabriel");

        System.out.println(p1.lerIdade());
        System.out.println(p1);
    }
}
