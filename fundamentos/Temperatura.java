package fundamentos;

public class Temperatura {
    public static void main(String[] args) {
        // (°F - 32) * 5 / 9 == °C

        double fahrenheit = 95.25;
        double fahr_to_celcius = (fahrenheit - 32) * 5 / 9; 

        System.out.println(fahrenheit + "°F -> " + fahr_to_celcius + "°C");
    }
}
