package model;

public class Carro {

    //b. Modifique as classes de modelo para que elas passem a conter mais um atributo, o
    //atributo de nome “id” (identificador);
    //c. Modifique cada objeto para que ele passe a conter um valor para o atributo id;

    private static int ProximoIdCarro = 1;

    private int id;
    private String marca;
    private String modelo;
    private int anoFabricacao;


    public Carro() {
        this.id = ProximoIdCarro;
        ProximoIdCarro++;
    }

    public Carro(int id,String marca, String modelo, int anoFabricacao) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.anoFabricacao = anoFabricacao;
    }

    public Carro(String marca,String modelo){
        this.id = ProximoIdCarro;
        ProximoIdCarro++;
        this.marca = marca;
        this.modelo = modelo;
    }

    public int getId(){return this.id;}

    public String getMarca() {
        return this.marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return this.modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    @Override
    public String toString() {
        return "\nCarro{" +
                "id=" + id +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", anoFabricacao=" + anoFabricacao +
                '}';
    }
}
