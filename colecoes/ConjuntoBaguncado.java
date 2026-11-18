package colecoes;

import java.util.HashSet;

public class ConjuntoBaguncado {
    public static void main(String[] args) {
        HashSet conjunto = new HashSet();

        conjunto.add(1.2); // adiciona algo ao set
        conjunto.add(true); // pode ser de diferentes tipos
        conjunto.add("Teste");
        conjunto.add(25);
        conjunto.add("T");

        System.out.println(conjunto.size());
    }
}
