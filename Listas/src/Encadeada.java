public class Encadeada {
    private No inicio;

    public Encadeada() {
        this.inicio = null;
    }

    public void inserirNoInicio(int valor){
        No novo = new No(valor);
        novo.proximo = inicio;
        inicio = novo;
    }

    public void inserirNoFinal(int valor){
        No novo = new No(valor);
        if (inicio == null){
            inicio = novo;
        } else {
            No atual = inicio;
            while (atual.proximo != null){
                atual = atual.proximo;
            }
            atual.proximo = novo;
        }
    }

    public void exibir(){
        No atual = inicio;
        while (atual != null) {
            System.out.print(atual.valor + " -> ");
            atual = atual.proximo;
        }
        System.out.println("null");
    }
}
