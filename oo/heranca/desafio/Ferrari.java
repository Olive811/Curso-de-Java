package oo.heranca.desafio;

public class Ferrari 
        extends Carro 
        implements Esportivo, Luxo 
{
    private boolean arCondicionadoLigado = false;
    
    public void ligarTurbo() {
        aceleracao = 5;
    }

    public void desligarTurbo() {
        aceleracao = 2;
    }

    public void ligarArCondicionado() {
        arCondicionadoLigado = true;
    }

    public void desligarArCondicionado() {
        arCondicionadoLigado = false;
    }
}
