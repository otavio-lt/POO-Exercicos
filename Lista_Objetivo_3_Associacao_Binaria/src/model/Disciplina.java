package model;

public class Disciplina {

    private long Codigo;
    private String Nome;

    public Disciplina() {
    }

    public Disciplina(long codigo, String nome) {
        Codigo = codigo;
        Nome = nome;
    }

    public long getCodigo() {
        return Codigo;
    }

    public void setCodigo(long codigo) {
        Codigo = codigo;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String nome) {
        Nome = nome;
    }

    @Override
    public String toString() {
        return "\nDisciplina{" +
                "Codigo=" + Codigo +
                ", Nome='" + Nome + '\'' +
                '}';
    }
}
