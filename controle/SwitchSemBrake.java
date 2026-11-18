package controle;

public class SwitchSemBrake {
    public static void main(String[] args) {
        // if(bool)...
        // while(bool)...
        // for (;bool;)
        // Switch
        
        String faixa = "preta";

        switch (faixa.toLowerCase()) {
            case "preta":
                System.out.println("Sei o Bassai-Dai...");
            
            case "marrom":
                System.out.println("Sei o Tekki Shodan");
            
            case "roxa":
                System.out.println("Sei o Heian Godan");
            
            case "verde":
                System.out.println("Sei o Heian Yodan");
            
            case "laranja":
                System.out.println("Sei o Heian Yodan");
            
            case "vermelha":
                System.out.println("Sei o Heian Sandan");

            case "amarela":
                System.out.println("Sei o Heian Nidan");
            
            case "branca":
                System.out.println("Sei o Taikyouku Shodan");
                break;
            
            default:
                System.out.println("Não sei");
        }
    }
}
