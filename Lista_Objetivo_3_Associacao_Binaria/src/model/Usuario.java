package model;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String Nome;
    private String email;
    private String telefone;
    private List<Corrida> corridas = new ArrayList<>();

    public Usuario() {
    }

    public Usuario(String email, String telefone, String nome) {
        this.email = email;
        this.telefone = telefone;
        Nome = nome;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String nome) {
        Nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public List<Corrida> getCorridas() {
        return corridas;
    }

    public void setCorridas(List<Corrida> corridas) {
        this.corridas = corridas;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "Nome='" + Nome + '\'' +
                ", email='" + email + '\'' +
                ", telefone='" + telefone + '}';
    }
}
