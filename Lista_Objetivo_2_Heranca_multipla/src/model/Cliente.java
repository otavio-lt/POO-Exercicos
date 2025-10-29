package model;

public class Cliente implements Investidor{

    private String nome;
    private String Sobrenome;
    private String ticker;
    private int qdeCotas;

    public Cliente(String nome, String sobrenome, String ticker, int qdeCotas) {
        this.nome = nome;
        Sobrenome = sobrenome;
        this.ticker = ticker;
        this.qdeCotas = qdeCotas;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return Sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        Sobrenome = sobrenome;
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
        return qdeCotas;
    }

    @Override
    public void setQdeCotas(int qdeCotas) {
        this.qdeCotas = qdeCotas;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nome='" + nome + '\'' +
                ", Sobrenome='" + Sobrenome + '\'' +
                ", ticker='" + ticker + '\'' +
                ", qdeCotas=" + qdeCotas +
                '}';
    }
}
