package oo.polimorfimsmo;

public class Pessoa {
    private double peso;

    public Pessoa(double peso) {
        setPeso(peso);
    }

    public void comer(Alimentacao comida) {
        this.peso += comida.getPeso();
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double novoPeso) {
        if (peso >= 0) {
            this.peso = novoPeso;
        }
    }
}
