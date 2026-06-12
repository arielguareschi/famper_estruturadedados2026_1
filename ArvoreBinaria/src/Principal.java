import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArvoreBinaria arvore = new ArvoreBinaria();

        int opcao;
        do {
            System.out.println("\nARVORE BINARIEs");
            System.out.println("1 - Inserir");
            System.out.println("2 - Buscar");
            System.out.println("3 - Remover");
            System.out.println("4 - Listar em ordem");
            System.out.println("5 - Listar em pré-ordem");
            System.out.println("6 - Listar em pós-ordem");
            System.out.println("7 - Verificar se a arvore existe");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();
            sc = new Scanner(System.in);

            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor: ");
                    int valor = sc.nextInt();
                    arvore.inserir(valor);
                    System.out.println("Valor inserido com sucesso!");
                    break;
                case 2:
                    System.out.print("Digite o valor: ");
                    int valorBusca = sc.nextInt();
                    if (arvore.buscar(valorBusca)){
                        System.out.println("Valor encontrado!");
                    } else {
                        System.out.println("Valor nao encontrado!2");
                    }
                    break;
                case 3:
                    System.out.print("Digite o valor: ");
                    int valorRemover = sc.nextInt();
                    arvore.remover(valorRemover);
                    System.out.println("Valor removido com sucesso!");
                    break;
                case 4:
                    System.out.println("Listar em ordem:");
                    arvore.listarEmOrdem();
                    break;
                case 5:
                    System.out.println("Listar em pré-ordem:");
                    arvore.listarPreOrdem();
                    break;
                case 6:
                    System.out.println("Listar em pós-ordem:");
                    arvore.listarPosOrdem();
                    break;
                case 7:
                    if (arvore.estaVazia()){
                        System.out.println("A arvore esta vazia!");
                    } else {
                        System.out.println("A arvore nao esta vazia!");
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
                    break;
            }
        } while (opcao != 0);
    }
}
