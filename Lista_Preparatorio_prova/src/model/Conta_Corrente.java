package model;

public class Conta_Corrente extends Conta implements Associado{

    private int qdeCotas;


    public Conta_Corrente() {
    }

    public Conta_Corrente(double saldo) {
        super(saldo);
    }

    public void setQdeCotas(int Cotas) {
        this.qdeCotas = Cotas;
    }

    @Override
    public void atualizar(double taxa) {
        this.saldo += this.saldo*taxa;
    }

    @Override
    public int getQdeCotas() {
        return this.qdeCotas;
    }

    @Override
    public String toString() {
        return "\nConta_Corrente{" +
                "saldo=" + saldo +
                ", qdeCotas=" + qdeCotas +
                '}';
    }
}
