public class Carro {

    public String placa;
    public String modelo;
    public String marca;

    public Carro(String placa, String modelo, String marca){
        this.placa = placa;
        this.modelo = modelo;
        this.marca = marca;
    }

    @Override
    public String toString(){
        return "Carro: " + this.placa +
                " - Modelo: " + this.modelo +
                " - Marca: " + this.marca;
    }

}
