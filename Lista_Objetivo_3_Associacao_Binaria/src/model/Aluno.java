package model;

import java.util.ArrayList;
import java.util.List;

public class Aluno {

    private long  Maticula;
    private String Nome;
    private String Sobrenome;
    private List<Disciplina> disciplina = new ArrayList<>();

    public Aluno() {
    }

    public Aluno(long maticula, String nome, String sobrenome) {
        Maticula = maticula;
        Nome = nome;
        Sobrenome = sobrenome;
    }

    public long getMaticula() {
        return Maticula;
    }

    public void setMaticula(long maticula) {
        Maticula = maticula;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String nome) {
        Nome = nome;
    }

    public String getSobrenome() {
        return Sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        Sobrenome = sobrenome;
    }

    public List<Disciplina> getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(List<Disciplina> disciplina) {
        this.disciplina = disciplina;
    }

    @Override
    public String toString() {
        return "\nAluno{" +
                "Maticula=" + Maticula +
                ", Nome='" + Nome + '\'' +
                ", Sobrenome='" + Sobrenome + '\'' +
                ", disciplinas=" + disciplina +
                '}';
    }
}
