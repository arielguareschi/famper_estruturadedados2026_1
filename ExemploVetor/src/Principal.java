public class Principal {

    // cria uma variavel do tipo vetor/array
    public static int[] numeros = new int[10];

    // uma funcao para adicionar no array, passando
    // o numero e a posicao
    public static void add(int numero, int posicao) {
        numeros[posicao] = numero;
    }

    // uma funcao para imprimir o array, passando
    // posicao por posicao
    public static void imprimir() {
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posicao: " + i + " - valor: " + numeros[i]);
        }
    }

    public static void remover(int posicao){
        numeros[posicao] = 0;
    }

    // crie uma funcao para inserir, onde vou passar somente o valor
    // e a função vai procurar a primeira posicao vazia e inserir
    // nela o valor e retornar qual a posicao foi inserido o valor.
    public static String inserir(int valor){
        for (int i = 0; i < numeros.length; i++){
            if (numeros[i] == 0){
                numeros[i] = valor;
                return "Adicionado na posicao: " + i;
            }
        }
        return "Array cheio";
    }

    public static void main(String[] args) {
        add(11, 2);
        add(22, 5);
        add(33, 8);
        add(44, 9);
        add(55, 1);
        imprimir();

        remover(1);
        imprimir();
        System.out.println(inserir(16));
        System.out.println(inserir(26));
        System.out.println(inserir(36));
        System.out.println(inserir(46));
        System.out.println(inserir(56));
        System.out.println(inserir(66));
        System.out.println(inserir(76));
        System.out.println(inserir(86));
    }
}
