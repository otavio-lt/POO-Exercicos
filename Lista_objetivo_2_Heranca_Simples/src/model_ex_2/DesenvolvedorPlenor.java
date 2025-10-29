package model_ex_2;

public class DesenvolvedorPlenor extends Desenvolvedor{

    public DesenvolvedorPlenor() {
        super();
    }

    public DesenvolvedorPlenor(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public double getBonus() {
        return getSalario()*0.5;
    }

    @Override
    public String toString() {
        return "\nDesenvolvedorPlenor{" +
                "nome='" + nome + '\'' +
                ", salario=" + salario +
                '}';
    }
}
