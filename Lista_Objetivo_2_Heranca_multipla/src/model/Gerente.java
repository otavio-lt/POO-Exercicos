package model;

public class Gerente extends Funcionario implements Investidor{

    private String ticker;
    private int qdeCotas;



    public Gerente(String nome, double salario, String ticker, int qdeCotas) {
        super(nome, salario);
        this.ticker = ticker;
        this.qdeCotas = qdeCotas;
    }

    @Override
    public double getBonus() {
        return getSalario()*0.1;
    }

    @Override
    public String getTicker() {
        return ticker;
    }

    @Override
    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    @Override
    public int getQdeCotas() {
        return this.qdeCotas;
    }

    @Override
    public void setQdeCotas(int qdeCotas) {
        this.qdeCotas += qdeCotas;
    }

    @Override
    public String toString() {
        return "Gerente{" +
                "nome='" + nome + '\'' +
                ", salario=" + salario +
                ", ticker='" + ticker + '\'' +
                ", qdeCotas=" + qdeCotas +
                '}';
    }
}
