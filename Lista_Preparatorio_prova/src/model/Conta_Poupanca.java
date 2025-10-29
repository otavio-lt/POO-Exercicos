package model;

public class Conta_Poupanca extends Conta{


    public Conta_Poupanca() {
    }

    public Conta_Poupanca(double saldo) {
        super(saldo);
    }

    @Override
    public void atualizar(double taxa) {
        this.saldo += this.saldo*taxa;
    }

    @Override
    public String toString() {
        return "\nConta_Poupanca{" +
                "saldo=" + saldo +
                '}';
    }
}
