package colecoes;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class ConjuntoComportado {
    public static void main(String[] args) {
        Set<String> lista = new TreeSet<String>();

        lista.add("Ana");
        lista.add("Carlos");
        lista.add("Luca");
        lista.add("Pedro");
        lista.add("Matias");

        for (String candidato: lista) {
            System.out.println(candidato);
        }

        Set<Integer> nums = new HashSet<>();

        nums.add(1);
        nums.add(24);
        nums.add(548);
        nums.add(65);
        nums.add(37);

        for (int n: nums) {
            System.out.println(n);
        }
    }
}
