package oo.polimorfimsmo;

public abstract class Alimentacao {
    protected double peso;

    public Alimentacao(double peso) {
        setPeso(peso);
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double novoPeso) {
        if (peso >= 0) {
            this.peso = novoPeso;
        }
    }

    protected void comer(Alimentacao alimento) {
        this.peso += alimento.getPeso();
    }
}
