package fundamentos;

class TiposPrimitivos {
    public static void main(String[] args) {
        /*
            Tipos primitivos: 
            
            Para números inteiros:
                - byte: Usa 1 byte (8 bits). Guarda números de -128 a 127.
                - short: Usa 2 bytes (16 bits). Guarda números de -32.768 a 32.767.
                - int: Usa 4 bytes (32 bits). É o padrão para números inteiros, indo de -2 bilhões a 2 bilhões.
                - long: Usa 8 bytes (64 bits). Guarda números inteiros muito grandes.
            
            Para números de ponto flutuante:
                - float: Usa 4 bytes (32 bits). Guarda decimais com menor precisão (usa um 'f' no final do valor).
                - double: Usa 8 bytes (64 bits). É o padrão para números decimais, com maior precisão.

            Caractere:
                - char: Usa 2 bytes (16 bits). Guarda um único caractere ou letra no formato Unicode.

            Booleano/lógico:
                - boolean: Guarda apenas dois valores lógicos: true (verdadeiro) ou false (falso).
        */

        // informações dum funcionário

        // tipos numéricos inteiros

        byte anosDeEmpresa = 23;
        short numeroDeVoos = 542;
        int id = 56789;
        long pontosAcumulados = 3_234_845_223L; // o underline é opcional e só ajuda a separar visualmente, mas o 'L'/'l' no final é obrigatório para definir que é long
        
        // tipos numéricos flutuantes

        float salario = 11_445.44f; // quando é float, deve-se colocar o 'f'/'F' no final
        double vendasAcumuladas = 2_991_797_103.01;

        // Tipo booleano

        boolean estaDeFerias = false; // ou true

        // Tipo caractere
        char letraFavorita = 's'; // só aceita 1 dígito, podendo ser letra, número, símbolo, utf8, etc.

        // Dias de empresa
        System.out.println(anosDeEmpresa * 365);

        // Número de viagens
        System.out.println(numeroDeVoos / 2);

        // Pontos por real
        System.out.println(pontosAcumulados / vendasAcumuladas);

        System.out.println(id + ": ganha -> " + salario);
        System.out.println("Férias? " + estaDeFerias);
        System.out.println("Letra favorita: " + letraFavorita);
    }
}