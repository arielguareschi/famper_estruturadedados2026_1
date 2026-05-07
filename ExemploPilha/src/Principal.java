public class Principal {

    private static Carro[] carros;
    private static int topo;

    public static void main(String[] args) {
        carros = new Carro[10];
        topo = 0;

        push(new Carro("aaa1234", "Gol", "VW"));
        push(new Carro("YAG2411", "Dolphin", "BYD"));
        push(new Carro("GOL1000", "Pole", "VW"));
        push(new Carro("BBB0101", "Escort", "VW"));

        System.out.println("Pilha");
        System.out.println("Ultimo elemento: " + stackPop());
        System.out.println("Tamanho " + size());
        System.out.println("Pilha vazia? " + empty());
        System.out.println("Removendo: " + pop());
        System.out.println("Removendo: " + pop());
        System.out.println("Removendo: " + pop());
        System.out.println("Removendo: " + pop());
        System.out.println("Removendo: " + pop());
        System.out.println("Pilha vazia? " + empty());

    }

    // empilhar um item na pilha
    public static void push(Carro carro) {
        carros[topo] = carro;
        topo++;
    }

    // remove um item da pilha e RETORNA ele
    public static Carro pop() {
        if (!empty()) {
            Carro carro = carros[size() - 1];
            carros[size() - 1] = null;
            topo--;
            return carro;
        }
        return null;
    }

    // retorna o elemento do topo da pilha
    public static Carro stackPop() {
        if (!empty()) {
            return carros[size() - 1];
        }
        return null;
    }

    // retorno o tamanho da pilha
    public static int size() {
        return topo;
    }

    // retorna SE a lista está vazia!
    public static boolean empty() {
        return (topo <= 0);
    }

}
