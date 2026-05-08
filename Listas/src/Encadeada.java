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

    public void inserirNoMeio(int valor, int posicao){
        if (posicao == 0){
            inserirNoInicio(valor);
            return;
        }

        No novo = new No(valor);
        No atual = inicio;
        int contador = 0;

        while( atual != null && contador < posicao - 1){
            atual = atual.proximo;
            contador++;
        }

        if (atual == null){
            System.out.println("Posicao invalida");
            return;
        }

        novo.proximo = atual.proximo;
        atual.proximo = novo;
    }

    public void exibir(){
        No atual = inicio;
        while (atual != null) {
            System.out.print(atual.valor + " -> ");
            atual = atual.proximo;
        }
        System.out.println("null");
    }

    public void removerDoInicio(){
        if (inicio == null) {
            System.out.println("Lista vazia");
            return;
        }
        inicio = inicio.proximo;
    }

    public void removerDoFinal(){
        if (inicio == null){
            System.out.println("Lista Vazia");
            return;
        }
        if (inicio.proximo == null){
            System.out.println("Lista com apenas 1 elemento");
            inicio = null;
            return;
        }

        No atual = inicio;
        while (atual.proximo.proximo != null){
            atual = atual.proximo;
        }

        atual.proximo = null;
    }

    public void removerDoMeio(int posicao){
        if (inicio == null){
            System.out.println("Lista vazia");
            return;
        }
        if (posicao == 0){
            removerDoInicio();
            return;
        }
        No atual = inicio;
        int contador = 0;
        while (atual.proximo != null && contador < posicao -1){
            atual = atual.proximo;
            contador++;
        }
        if (atual.proximo == null){
            System.out.println("posicao invalida");
            return;
        }

        atual.proximo = atual.proximo.proximo;

    }

    public void buscarElemento(int valor){
        if (inicio == null){
            System.out.println("Lista vazia");
            return;
        }
        No atual = inicio;
        int posicao = 0;
        while (atual != null){
            if (atual.valor == valor){
                System.out.println("Valor na posicao " + posicao);
                return;
            }
            atual = atual.proximo;
            posicao++;
        }
        System.out.println("Valor nao encontrado");
    }
}
