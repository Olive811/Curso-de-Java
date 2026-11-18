package oo.composicao.desafio;

import java.util.ArrayList;
import java.util.List;

public class ClienteMain {
    public static void main(String[] args) {
        // Itens: Produtos

        Item livroDeLatim = new Item(
            new Produto("Aprendendo Latim", 199.90), 3
        );

        Item livroDeQuimica = new Item(
            new Produto("Química - Ricardo Feltre", 10), 3
        );

        List<Item> livros = new ArrayList<Item>();
        livros.add(livroDeLatim);
        livros.add(livroDeQuimica);

        Compra compraLivros = new Compra(livros);

        Item canetaBicGelosity = new Item(
            new Produto("Caneta Bic Gelosity", 4.5), 4
        );

        Item caderno20Materias = new Item(
            new Produto("Caderno 20 matérias", 44.85), 2
        );

        Item farda = new Item(
            new Produto("Fardamento padrão", 55), 2
        );

        List<Item> itensEscolares = new ArrayList<Item>();
        itensEscolares.add(canetaBicGelosity);
        itensEscolares.add(caderno20Materias);
        itensEscolares.add(farda);

        Compra compraItensEscolares = new Compra(itensEscolares);

        List<Compra> comprasTotais = new ArrayList<Compra>();
        comprasTotais.add(compraLivros);
        comprasTotais.add(compraItensEscolares);

        Cliente klauber = new Cliente("Klauber", comprasTotais);
        System.out.println("Cliente: " + klauber.nome);
        System.out.println("Valor total: R$ " + klauber.totalDeCompras());
    }
}
