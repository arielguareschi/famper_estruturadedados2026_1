public class DuplamenteEncadeada {
    private NoDuplo inicio;
    private NoDuplo fim;

    public DuplamenteEncadeada() {
        this.inicio = null;
        this.fim = null;
    }

    public void inserirNoInicio(int valor){
        NoDuplo novo = new NoDuplo(valor);
        if (inicio == null){
            inicio = novo;
            fim = novo;
        } else {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
        }
    }

    public void inserirNoFinal(int valor){
        NoDuplo novo = new NoDuplo(valor);
        if (inicio == null){
            inicio = novo;
            fim = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
    }

    public void inserirNoMeio(int valor, int posicao){
        if (posicao < 0){
            System.out.println("Posicao invalida");
            return;
        }
        if (posicao == 0){
            inserirNoInicio(valor);
            return;
        }
        NoDuplo atual = inicio;
        int contador = 0;
        while (atual != null && contador < posicao - 1){
            atual = atual.proximo;
            contador++;
        }
        if (atual == null) {
            System.out.println("Posicao invalida");
            return;
        }
        NoDuplo novo = new NoDuplo(valor);
        novo.proximo = atual.proximo;
        novo.anterior = atual;

        atual.proximo.anterior = novo;
        atual.proximo = novo;
    }

    public void listar(){
        if (inicio == null){
            System.out.println("Lista vazia");
            return;
        }
        NoDuplo atual = inicio;
        System.out.println("Elementos da lista:");
        while (atual != null){
            System.out.print(atual.valor + " <-> ");
            atual = atual.proximo;
        }
        System.out.println("null");
    }
}
