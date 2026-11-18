package classe;

public class ValorVsReferencia {
    public static void main(String[] args) {
        
        double a = 2;
        double b = a; // atribuição de valor

        System.out.println(a);
        System.out.println(b);
        System.out.println();

        a++;
        b--;

        System.out.println(a);
        System.out.println(b);
        System.out.println();
        
        Data d1 = new Data(1, 6, 2022);
        Data d2 = d1;

        d1.dia = 31;
        d2.mes = 12;

        d1.ano = 2025;

        System.out.println(d1.dia);
        System.out.println(d1.mes);
        System.out.println(d1.ano);

        System.out.println(d2.dia);
        System.out.println(d2.mes);
        System.out.println(d2.ano);
    };
}
