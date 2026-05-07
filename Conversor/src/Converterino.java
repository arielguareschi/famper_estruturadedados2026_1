import java.util.Scanner;

public class Converterino {

    public static void main(String[] args) {
        System.out.println("Digite a temperatura em Celsius:");
        Scanner ledor = new Scanner(System.in);
        Double tempCelsius = ledor.nextDouble();
        Double tempFah = (tempCelsius * 9/5) + 32;
        System.out.println("Temperatura em Fahrenheit: " + tempFah);
    }
}
