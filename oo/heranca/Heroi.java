package oo.heranca;

public class Heroi extends Jogador {
    // isso significa que Herói herda de Jogador
    // entao o que é de Jogador também funciona para Herói

    Heroi(int x, int y){
        super(x, y);
    }

    boolean atacar(Jogador oponente) {
        boolean ataque1 = super.atacar(oponente);
        boolean ataque2 = super.atacar(oponente);

        boolean ataqueEfetivo = ataque1 || ataque2;

        return ataqueEfetivo;
    }
}