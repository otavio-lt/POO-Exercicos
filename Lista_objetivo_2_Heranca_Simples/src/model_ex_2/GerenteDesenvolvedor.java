package model_ex_2;

public class GerenteDesenvolvedor extends Gerente{


    public GerenteDesenvolvedor() {
        super();
    }

    public GerenteDesenvolvedor(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public double getBonus() {
        return getSalario()*0.2;
    }

    @Override
    public String toString() {
        return "\nGerenteDesenvolvedor{" +
                "nome='" + nome + '\'' +
                ", salario=" + salario +
                '}';
    }
}
