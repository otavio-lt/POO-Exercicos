package model_ex_2;

public class GerenteGeral extends Gerente{


    public GerenteGeral() {
    }

    public GerenteGeral(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public double getBonus() {
        return getSalario()*0.4;
    }

    @Override
    public String toString() {
        return "\nGerenteGeral{" +
                "nome='" + nome + '\'' +
                ", salario=" + salario +
                '}';
    }
}
