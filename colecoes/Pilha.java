package colecoes;

import java.util.ArrayDeque;
import java.util.Deque;

public class Pilha {
    public static void main(String[] args) {
        Deque<String> livros = new ArrayDeque<>();

        livros.add("Pinochio");
        livros.push("Viagem ao Centro da Terra");
        livros.push("Volta ao mundo em 80 dias");
        livros.push("Crime e Castigo");

        // System.out.println(livros.peek());
        // System.out.println(livros.poll());
        // System.out.println(livros.poll());
        // System.out.println(livros.poll());
        // System.out.println(livros.poll());
        // System.out.println(livros.poll()); // null

        for (String livro: livros) {
            System.out.println(livro);
        }
    }
}
