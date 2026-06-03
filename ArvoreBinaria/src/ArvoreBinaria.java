public class ArvoreBinaria {
    private No raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    public boolean estaVazia() {
        return (this.raiz == null);
    }

    private No inserirRecursivo(No atual, int valor) {
        if (atual == null) {
            return new No(valor);
        }
        if (valor < atual.valor) {
            atual.esquerda = inserirRecursivo(atual.esquerda, valor);
        } else if (valor > atual.valor) {
            atual.direita = inserirRecursivo(atual.direita, valor);
        } else {
            System.out.println("Valor já existe");
        }
        return atual;
    }

    public void inserir(int valor) {
        raiz = inserirRecursivo(raiz, valor);
    }

    private boolean buscarRecursivo(No atual, int valor) {
        if (atual == null) {
            return false;
        }
        if (valor == atual.valor) {
            return true;
        }
        if (valor < atual.valor) {
            return buscarRecursivo(atual.esquerda, valor);
        } else {
            return buscarRecursivo(atual.direita, valor);
        }
    }

    public boolean buscar(int valor) {
        return buscarRecursivo(raiz, valor);
    }

    private int encontrarMenorValor(No no) {
        int menor = no.valor;
        while (no.esquerda != null) {
            menor = no.esquerda.valor;
            no = no.esquerda;
        }
        return menor;
    }

    private No removerRecursivo(No atual, int valor) {
        if (atual == null) {
            System.out.println("Valor nao encontrado!");
            return null;
        }

        if (valor < atual.valor) {
            atual.esquerda = removerRecursivo(atual.esquerda, valor);
        } else if (valor > atual.valor) {
            atual.direita = removerRecursivo(atual.direita, valor);
        } else {
            // Caso 1: nó sem filhos
            if (atual.esquerda == null && atual.direita == null) {
                return null;
            }

            // Caso 2: nó tem so filho direito
            if (atual.esquerda == null) {
                return atual.direita;
            }

            // Caso 3: no tem apenas o filho esquerdo
            if (atual.direita == null) {
                return atual.esquerda;
            }

            // Caso 4: tem os dois filhos
            int menor = encontrarMenorValor(atual.direita);
            atual.valor = menor;
            atual.direita = removerRecursivo(atual.direita, menor);
        }
        return atual;
    }

    public void remover(int valor) {
        raiz = removerRecursivo(raiz, valor);
    }

    private void listarEmOrdemRecursivo(No atual) {
        if (atual != null) {
            listarEmOrdemRecursivo(atual.esquerda);
            System.out.print(atual.valor + " ");
            listarEmOrdemRecursivo(atual.direita);
        }
    }

    public void listarEmOrdem() {
        if (estaVazia()) {
            System.out.println("A arvore esta vazia!");
        } else {
            listarEmOrdemRecursivo(raiz);
            System.out.println();
        }
    }

    private void listarPreOrdemRecursivo(No atual) {
        if (atual != null) {
            System.out.print(atual.valor + " ");
            listarPreOrdemRecursivo(atual.esquerda);
            listarPreOrdemRecursivo(atual.direita);
        }
    }

    public void listarPreOrdem() {
        if (estaVazia()) {
            System.out.println("A arvore esta vazia!");
        } else {
            listarPreOrdemRecursivo(raiz);
            System.out.println();
        }
    }

    private void listarPosOrdemRecursivo(No atual) {
        if (atual != null) {
            listarPreOrdemRecursivo(atual.esquerda);
            listarPreOrdemRecursivo(atual.direita);
            System.out.print(atual.valor + " ");
        }
    }

    public void listarPosOrdem() {
        if (estaVazia()) {
            System.out.println("A arvore esta vazia!");
        } else {
            listarPosOrdemRecursivo(raiz);
            System.out.println();
        }
    }
}
