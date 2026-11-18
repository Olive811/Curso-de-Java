package classe;

public class Data {
    // atributos
    int dia;
    int mes;
    int ano;

    // construtores
    public Data (int dia, int mes, int ano) {
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    public Data () {
        // construtor padrão
    }

    String obterDataFormatada() {
        return String.format("%d/%d/%d", this.dia, this.mes, this.ano);
    }
}
