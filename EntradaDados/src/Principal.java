import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nome = sc.nextLine();
        System.out.println("Nome da pessoa: " + nome + " incluido");

        for (int j = 1; j <= 75; j++) {
            System.out.println("Tabuada do " + j);
            for (int i = 1; i <= 10; i++) {
                int resultado = i * j;
                System.out.println(j + " x " + i + " = " + resultado);
            }
        }
    }
}
