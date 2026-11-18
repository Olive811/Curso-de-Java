package oo.heranca.teste;

import oo.heranca.desafio.Fusca;
import oo.heranca.desafio.UnoQuadradao;

public class CarroMain {
    public static void main(String[] args) {
        Fusca fuscaoPreto = new Fusca();
        UnoQuadradao unoQuadradao = new UnoQuadradao();

        System.out.println(fuscaoPreto.velocidade);
        System.out.println(unoQuadradao.velocidade);
        System.out.println();

        fuscaoPreto.acelerar(1);
        unoQuadradao.acelerar(1);

        System.out.println(fuscaoPreto.velocidade);
        System.out.println(unoQuadradao.velocidade);
        System.out.println();


        fuscaoPreto.acelerar(1);
        unoQuadradao.acelerar(1);

        System.out.println(fuscaoPreto.velocidade);
        System.out.println(unoQuadradao.velocidade);
    }
}
