package oo.heranca.desafio;

public class UnoQuadradao extends Carro {
    public String fabricante =     "Fiat";
    public String nome =           "Uno Quadradão";
    public String modelo =         "Uno Mille EP";
    public String tipoMotor;
    public double velocidade =     0;
    public boolean boostDeEscada = true;
    public double aceleracao =     boostDeEscada ? 12 : 4;

    public void acelerar(int vezesAceleracao) {
        velocidade += aceleracao * vezesAceleracao;
    }

    public void frear(int vezesAceleracao) {
        if (velocidade < (aceleracao * vezesAceleracao)) {
            velocidade = 0;
        } else {
            velocidade -= aceleracao * vezesAceleracao;
        }
    }
}
