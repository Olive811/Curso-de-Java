package colecoes;

import java.util.ArrayList;

public class Lista {
    public static void main(String[] args) {
        ArrayList<Usuario> listaUsuarios = new ArrayList<>();

        Usuario u1 = new Usuario("Anna");

        listaUsuarios.add(u1);
        listaUsuarios.add(new Usuario("Carlos"));
        listaUsuarios.add(new Usuario("Lia"));
        listaUsuarios.add(new Usuario("Bia"));
        listaUsuarios.add(new Usuario("Manu"));

        System.out.println(listaUsuarios.get(3)); // acessar pelo índice

        System.out.println();

        for (Usuario u: listaUsuarios) {
            System.out.println(u.nome);
        }

        System.out.println();

        System.out.println(
            " >> removido >> " + listaUsuarios.remove(1)
        );

        System.out.println(
            "Tem? " + listaUsuarios.contains(new Usuario("Lia"))
        );
    }
}
