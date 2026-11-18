package classe;

public class Jantar {
    // classe pessoa (nome, peso) [método comer(objeto comida):  aumenta o peso da pessoa]
    // classe comida (nome, peso)
    // classe jantar (tem o main)

    public static void main(String[] args) {
        Pessoa aluno = new Pessoa("Gabriel", 92.3);
        Comida janta = new Comida("Arroz com frango", 600);

        aluno.comer(janta);
        
        System.out.println(
                        "Novo peso do " 
                        + aluno.nome 
                        + ": "
                        + aluno.peso
                        + " kg");
    }
}
