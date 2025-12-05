package model;

public class Veiculo {

    private String placa;
    private String renavam;
    private String fabrica;
    private String modelo;
    private int anoDeFabricacao;
    private Motorista motorista;

    public Veiculo() {
    }

    public Veiculo(String placa, String renavam, String fabrica, String modelo, int anoDeFabricacao, Motorista motorista) {
        this.placa = placa;
        this.renavam = renavam;
        this.fabrica = fabrica;
        this.modelo = modelo;
        this.anoDeFabricacao = anoDeFabricacao;
        this.motorista = motorista;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getRenavam() {
        return renavam;
    }

    public void setRenavam(String renavam) {
        this.renavam = renavam;
    }

    public String getFabrica() {
        return fabrica;
    }

    public void setFabrica(String fabrica) {
        this.fabrica = fabrica;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnoDeFabricacao() {
        return anoDeFabricacao;
    }

    public void setAnoDeFabricacao(int anoDeFabricacao) {
        this.anoDeFabricacao = anoDeFabricacao;
    }

    public Motorista getMotorista() {
        return motorista;
    }

    public void setMotorista(Motorista motorista) {
        this.motorista = motorista;
    }

    @Override
    public String toString() {
        return "Veiculo{" +
                "placa='" + placa + '\'' +
                ", renavam='" + renavam + '\'' +
                ", fabrica='" + fabrica + '\'' +
                ", modelo='" + modelo + '\'' +
                ", anoDeFabricacao=" + anoDeFabricacao +
                '}';
    }
}
