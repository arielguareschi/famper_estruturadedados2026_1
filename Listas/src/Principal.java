public class Principal {

    public static void main(String[] args) {
        Encadeada encadeada = new Encadeada();
        encadeada.inserirNoInicio(1);
        encadeada.inserirNoInicio(2);
        encadeada.inserirNoInicio(3);
        encadeada.exibir();
        encadeada.inserirNoFinal(4);
        encadeada.exibir();
    }
}
