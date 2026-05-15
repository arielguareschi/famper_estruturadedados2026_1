public class DuplamenteEncadeada {
    private NoDuplo inicio;
    private NoDuplo fim;

    public DuplamenteEncadeada() {
        this.inicio = null;
        this.fim = null;
    }

    public void inserirNoInicio(int valor) {
        NoDuplo novo = new NoDuplo(valor);
        if (inicio == null) {
            inicio = novo;
            fim = novo;
        } else {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
        }
    }

    public void inserirNoFinal(int valor) {
        NoDuplo novo = new NoDuplo(valor);
        if (inicio == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
    }

    public void inserirNoMeio(int valor, int posicao) {
        if (posicao < 0) {
            System.out.println("Posicao invalida");
            return;
        }
        if (posicao == 0) {
            inserirNoInicio(valor);
            return;
        }
        NoDuplo atual = inicio;
        int contador = 0;
        while (atual != null && contador < posicao - 1) {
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

    public void listar() {
        if (inicio == null) {
            System.out.println("Lista vazia");
            return;
        }

        NoDuplo atual = inicio;
        System.out.println("Elementos da lista:");
        while (atual != null) {
            System.out.print(atual.valor + " <-> ");
            atual = atual.proximo;
        }
        System.out.println("null");
    }

    public void removerDoInicio() {
        if (inicio == null) {
            System.out.println("lista vazia");
            return;
        }
        System.out.println("Removendo do inicio");
        if (inicio == fim) {
            inicio = null;
            fim = null;
        } else {
            inicio = inicio.proximo;
            inicio.anterior = null;
        }
    }

    public void removerDoFinal() {
        if (fim == null) {
            System.out.println("lista vazia");
            return;
        }
        System.out.println("Removendo do final");
        if (inicio == fim) {
            inicio = null;
            fim = null;
        } else {
            fim = fim.anterior;
            fim.proximo = null;
        }
    }

    public void removerDoMeio(int posicao) {
        if (inicio == null) {
            System.out.println("lista vazia");
            return;
        }
        if (posicao < 0) {
            System.out.println("Posicao invalida");
            return;
        }
        if (posicao == 0) {
            removerDoInicio();
            return;
        }
        NoDuplo atual = inicio;
        int contador = 0;
        while (atual != null && contador < posicao) {
            atual = atual.proximo;
            contador++;
        }

        if (atual == null) {
            System.out.println("Posicao invalida");
            return;
        }
        if (atual == fim) {
            removerDoFinal();
            return;
        }
        System.out.println("Removendo do meio");
        atual.anterior.proximo = atual.proximo;
        atual.proximo.anterior = atual.anterior;
    }

    public void buscarElemento(int valor) {
        if (inicio == null) {
            System.out.println("lista vazia");
            return;
        }
        NoDuplo atual = inicio;
        int posicao = 0;

        while (atual != null) {
            if (atual.valor == valor) {
                System.out.println("Valor encontrado na posicao "
                        + posicao);
                return;
            }
            atual = atual.proximo;
            posicao++;
        }
        System.out.println("Valor nao encontrado");
    }

    public boolean existe(int valor) {
        if (inicio == null) {
            return false;
        }
        NoDuplo atual = inicio;
        while (atual != null) {
            if (atual.valor == valor) {
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }
}
