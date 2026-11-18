package lambdas;

public class Produto extends Object{
    // é meio inútil herdar de Object, pois toda classe herda dela automaticamente

    final String nome;
    final double preco;
    final double desconto;

    public Produto(String nome, double preco, double desconto) {
        this.nome = nome;
        this.preco = preco;
        this.desconto = desconto;
    }
}
