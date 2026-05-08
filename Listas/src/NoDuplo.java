public class NoDuplo {
    public int valor;
    public NoDuplo anterior;
    public NoDuplo proximo;

    public NoDuplo(int valor) {
        this.valor = valor;
        this.anterior = null;
        this.proximo = null;
    }
}
