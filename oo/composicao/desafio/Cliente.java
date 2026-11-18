package oo.composicao.desafio;

import java.util.List;

public class Cliente {
    String nome;
    List<Compra> compras;

    Cliente (String nome, List<Compra> compras) {
        this.nome = nome;
        this.compras = compras;
    }

    // deve-se criar um método para calcular um total
    // do que foi gasto pelo cliente

    double totalDeCompras() {
        double total = 0;

        for (Compra compra: compras) {
            total += compra.obterValorTotal();
        }

        return total;
    }
}
