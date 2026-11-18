package fundamentos.operadores;

public class DesafioLogicos {
    public static void main(String[] args) {
        // Trabalho na terça (V ou F)

        // Trabalho na quinta (V ou F)

        // Se os dois trabalhos derem certo, vou comprar uma
        // TV de 50 polegadas
        // Se só um dos trabalhos der certo, vou comprar uma
        // TV de 32 polegadas
        // Se pelo menos alguma compra de TV for feita, se
        // vai tomar sorvete de qualquer modo
        // Se nenhum dos trabalhos derem certo, fica-se em casa
        // Então ficarão com fome, pois não comem sorvete, mas
        // pelo menos é mais saudável

        boolean trabalhoTerca = false;
        boolean trabalhoQuinta = false;
        boolean tomarSorvete = false;

        if (trabalhoQuinta && trabalhoTerca) {
            tomarSorvete = true;

            System.out.println("vamos ao shopping comprar uma TV de 50 polegadas!");
        } else if (trabalhoQuinta || trabalhoTerca) {
            tomarSorvete = true;

            System.out.println("vamos ao shopping comprar uma TV de 32 polegadas!");
        } else {
            tomarSorvete = false;
        }

        if (tomarSorvete) {
            System.out.println("Bora comprar um sorvetão também!");
        } else {
            System.out.println("Sem sorvete, mas saudável, aí sim!");
            System.out.println("Mas sem TV rochedo, então não foi tão bom assim.");
        }
    }
}
