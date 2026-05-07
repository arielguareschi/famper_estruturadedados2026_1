import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true){
            System.out.println("Selecione uma opção:");
            System.out.println("1 - Adicionar");
            System.out.println("2 - Excluir");
            System.out.println("3 - Listar");
            System.out.println("X - Sair");
            String opt = sc.nextLine();
            if (opt.equalsIgnoreCase("x")){
                break;
            } else if (opt.equalsIgnoreCase("1")){
                System.out.println("Adicionar");
            } else if (opt.equalsIgnoreCase("2")){
                System.out.println("Excluir");
            } else if (opt.equalsIgnoreCase("3")){
                System.out.println("Listar");
            }
        }
        String nick = sc.nextLine();
        int idade = sc.nextInt();
        Double salario = sc.nextDouble();

        String[] nomes = new String[1000];
        nomes[0] = "Apolonio";
        nomes[1] = "Maria";
        nomes[2] = "Kovalski";
        nomes[3] = "Carrara";

        System.out.println(nomes[0]);

    }
}
