package oo.encapsulamento;

public class Pessoa {
    private String nome;
    private  int idade;

    public Pessoa(int idade, String nome){
        setNome(nome);
        alterarIdade(idade);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int lerIdade() {
        return idade;
    }

    public void alterarIdade(int novaIdade) {
        if (novaIdade >= 0 && novaIdade < 120) {
            this.idade = novaIdade;
        } else {
            System.out.println("Idade inválida");
        }
    }

    @Override
    public String toString() {
        return "Olá, eu sou o " + getNome() 
                + " e tenho " + lerIdade() + " anos.";
    }
}
