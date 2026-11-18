package oo.heranca.desafio;

public class Carro {
    public String fabricante;
    public String nome;
    public String modelo;
    public String tipoMotor;
    public double velocidade;
    // final double VELOCIDADE_MAXIMA;
    public double aceleracao = 1;

    

    // métodos acelerar e frear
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