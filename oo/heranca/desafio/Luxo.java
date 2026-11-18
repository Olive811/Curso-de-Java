package oo.heranca.desafio;

public interface Luxo {
    void ligarArCondicionado();
    void desligarArCondicionado();

    default int nivelDoArCond() {
        return 1; // caso não se implemente, já se tem uma padrão
    }
}
