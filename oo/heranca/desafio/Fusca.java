package oo.heranca.desafio;

public class Fusca extends Carro {
    public String fabricante =     "Volkswagen";
    public String nome =           "Fuscão";
    public String modelo =         "Fusca 1500";
    public String tipoMotor;
    public double velocidade =     0;
    public double aceleracao =     4;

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
