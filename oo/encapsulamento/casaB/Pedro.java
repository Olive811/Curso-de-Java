package oo.encapsulamento.casaB;

import oo.encapsulamento.casaA.Ana;

public class Pedro extends Ana {
    Ana mae = new Ana();

    void testeAcessos() {
        // System.out.println(mae.segredo);
        // System.out.println(mae.facoDentroDecasa);
        // System.out.println(mae.formaDeFalar); // acessar protected por instância não pode
        System.out.println(formaDeFalar); // acessar o protected via herança pode
        System.out.println(mae.todosSabem);
    }
}
