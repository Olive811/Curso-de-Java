package classe;

public class Pessoa {
    String nome;
    double peso = 0;

    Pessoa (String nome, double peso) {
        this.nome = nome;
        this.peso = peso;
    }

    void comer (Comida alimento) {
        if (alimento != null) {
            System.out.println(
                this.nome + " comeu " + alimento.nome);
            
            System.out.println(
                "O alimento pesa " + alimento.peso + " gramas.");
            
            this.peso += alimento.peso / 1000;
        }
    }
}
