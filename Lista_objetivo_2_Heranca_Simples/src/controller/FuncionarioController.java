package controller;

import model.Desenvolvedor;
import model.Funcionario;
import model.Gerente;
import model_ex_2.*;

import java.util.ArrayList;
import java.util.List;

public class FuncionarioController {
    public static void main(String[] args) {



        System.out.println("\n------------ Exercicio_1 ------------");

        //a) Interprete o diagrama de classes abaixo na tecnologia Java;
        //b) Organize o projeto em camadas MVC;


        //c) Crie, no mínimo, duas instâncias de cada classe deste diagrama (das possíveis) em um
        //controlador específico. Tenha o cuidado de criar estas instâncias de diferentes formas, ou
        //seja, utilize construtores padrão e parametrizado;

        Funcionario dev1 = new Desenvolvedor();
        Funcionario dev2 = new Desenvolvedor("mario",2000);

        Funcionario gr1 = new Gerente();
        Funcionario gr2 = new Gerente("Luide",10_000);

        //d) Imprima os objetos que você criou;

        System.out.println("\n------------ Exercicio_1 - C,D ------------");

        System.out.println(dev1);
        System.out.println(dev2);
        System.out.println(gr1);
        System.out.println(gr2);

        //e) Altere o estado dos objetos criados com o construtor padrão, tenha o cuidado de atribuir
        //valores válidos aos atributos, e imprima-os;

        System.out.println("\n------------ Exercicio_1 - E,F ------------");

        dev1.setNome("Bowser");
        dev1.setSalario(2_000);

        gr1.setNome("Peach");
        gr1.setSalario(10_000);

        //f) Faça o programa retornar o bônus de cada um dos funcionários, seguindo a seguinte regra:
        //para Gerente = 20%, e para Desenvolvedor = 5%. Imprima-os.


        System.out.println(dev1 + " Bonus: " + dev1.getBonus());
        System.out.println(dev2 + " Bonus: " + dev2.getBonus());
        System.out.println(gr1 + " Bonus: " + gr1.getBonus());
        System.out.println(gr2 + " Bonus: " + gr2.getBonus());


        //g) Responda as seguintes questões (coloque suas respostas como comentário no controlador):
        //i) Foi possível criar instâncias da classe Funcionario? Justifique sua resposta.

        // Resposta: nao pois a classe Funcionario e abstrata.

        //ii) Onde você inseriu asregras de negócio solicitadas na questão “f”? Na classe Controller?
        //Na classe Funcionário? Ou nas classes Gerente e Desenvolvedor? Justifique sua
        //resposta

        // Resposta: as regras de negocio foram colocadas nas classes gerente e desenvolvedor pois por meio do polimorfismo
        // nos utilizamos o override nos valores do getBonus de cada classe.


        System.out.println("\n------------ Exercicio_2 ------------");


        //a) Suponha que os funcionários apresentados no diagrama de classes abaixo fazem parte de
        //uma empresa, então, crie uma coleção de objetos para representar a estrutura de
        //funcionários dessa empresa;

        //Resposta: ja realizado;


        //b) Acrescente na coleção criada no item “a” vinte funcionários, sendo, 2 gerentes e 18
        //desenvolvedores. Onde:

        //i) O gerente geral recebe por mês o salário de R$ 6.500,00 mais 40% de bônus;

        //ii) O gerente de desenvolvimento R$ 4.500,00 mais 20% de bônus;

        //iii) Os dezoito desenvolvedores estão divididos em grupos salariais, 6 são sênior que
        //recebem R$ 3.500,00 por mês mais 10% de bônus, 6 são pleno e recebem R$ 2.500,00
        //por mês mais 5% de bônus, e os demais são júnior e recebem R$ 1.800,00 por mês mais
        //5% de bônus.


        System.out.println("\n------------ Exercicio_2 -A,B,C,D ------------\n");

        //a) Suponha que os funcionários apresentados no diagrama de classes abaixo fazem parte de
        //uma empresa, então, crie uma coleção de objetos para representar a estrutura de
        //funcionários dessa empresa;
        //b) Acrescente na coleção criada no item “a” vinte funcionários, sendo, 2 gerentes e 18
        //desenvolvedores. Onde:
        //i) O gerente geral recebe por mês o salário de R$ 6.500,00 mais 40% de bônus;
        //ii) O gerente de desenvolvimento R$ 4.500,00 mais 20% de bônus;
        //iii) Os dezoito desenvolvedores estão divididos em grupos salariais, 6 são sênior que
        //recebem R$ 3.500,00 por mês mais 10% de bônus, 6 são pleno e recebem R$ 2.500,00
        //por mês mais 5% de bônus, e os demais são júnior e recebem R$ 1.800,00 por mês mais
        //5% de bônus.
        //c) Calcule e imprima qual é a folha salarial dessa empresa, COM bônus;
        //d) Calcule e imprima qual é a folha salarial dessa empresa, SEM bônus;

        model_ex_2.Funcionario  Gg = new GerenteGeral("Gg",6500.0);

        model_ex_2.Funcionario  Gd = new GerenteDesenvolvedor("Gd",4500.0);


        model_ex_2.Funcionario Ds1 = new DesenvolvedorSenior("ds1",3500.0);
        model_ex_2.Funcionario Ds2 = new DesenvolvedorSenior("ds2",3500.0);
        model_ex_2.Funcionario Ds3 = new DesenvolvedorSenior("ds3",3500.0);
        model_ex_2.Funcionario Ds4 = new DesenvolvedorSenior("ds4",3500.0);
        model_ex_2.Funcionario Ds5 = new DesenvolvedorSenior("ds5",3500.0);
        model_ex_2.Funcionario Ds6 = new DesenvolvedorSenior("ds6",3500.0);

        model_ex_2.Funcionario Dp1 = new DesenvolvedorPlenor("Dp1",2500.0);
        model_ex_2.Funcionario Dp2 = new DesenvolvedorPlenor("Dp2",2500.0);
        model_ex_2.Funcionario Dp3 = new DesenvolvedorPlenor("Dp3",2500.0);
        model_ex_2.Funcionario  Dp4 = new DesenvolvedorPlenor("Dp4",2500.0);
        model_ex_2.Funcionario  Dp5 = new DesenvolvedorPlenor("Dp5",2500.0);
        model_ex_2.Funcionario  Dp6 = new DesenvolvedorPlenor("Dp6",2500.0);

        model_ex_2.Funcionario  Dj1 = new DesenvolvedorJunior("Dj1",1800.0);
        model_ex_2.Funcionario  Dj2 = new DesenvolvedorJunior("Dj2",1800.0);
        model_ex_2.Funcionario  Dj3 = new DesenvolvedorJunior("Dj3",1800.0);
        model_ex_2.Funcionario  Dj4 = new DesenvolvedorJunior("Dj4",1800.0);
        model_ex_2.Funcionario  Dj5 = new DesenvolvedorJunior("Dj5",1800.0);
        model_ex_2.Funcionario  Dj6 = new DesenvolvedorJunior("Dj6",1800.0);

        List<model_ex_2.Funcionario> Funcionarios = new ArrayList<>();

        Funcionarios.add(Gg);
        Funcionarios.add(Gd);

        Funcionarios.add(Ds1);
        Funcionarios.add(Ds2);
        Funcionarios.add(Ds3);
        Funcionarios.add(Ds4);
        Funcionarios.add(Ds5);
        Funcionarios.add(Ds6);

        Funcionarios.add(Dp1);
        Funcionarios.add(Dp2);
        Funcionarios.add(Dp3);
        Funcionarios.add(Dp4);
        Funcionarios.add(Dp5);
        Funcionarios.add(Dp6);

        Funcionarios.add(Dj1);
        Funcionarios.add(Dj2);
        Funcionarios.add(Dj3);
        Funcionarios.add(Dj4);
        Funcionarios.add(Dj5);
        Funcionarios.add(Dj6);

        double ac1=0;
        double ac2=0;
        for (model_ex_2.Funcionario Funcionario : Funcionarios){
            ac1 += Funcionario.getSalario()+Funcionario.getBonus();
            ac2 += Funcionario.getSalario();
        }
        System.out.println("Valor da folha salarial com Bonus: " + ac1);
        System.out.println("Valor da folha salarial sem Bonus: " + ac2);

        System.out.println("\n------------ Exercicio_2 -E ------------\n");

        //e) Calcule e imprima o valor do bônus e o salário bruto de cada um dos funcionários dessa
        //empresa;
        //f) Calcule e imprima a nova folha salarial dessa empresa, caso todos os funcionários,
        //independente de cargo, tenham um reajuste salarial de 5%.


        for (model_ex_2.Funcionario Funcionario : Funcionarios){
            System.out.println("Nome: " + Funcionario.getNome() + " Salario: " + Funcionario.getSalario() + " Bonus: " + Funcionario.getBonus());
        }
        System.out.println("\n------------ Exercicio_2 -F ------------\n");
        for(model_ex_2.Funcionario Funcionario : Funcionarios){
            Funcionario.setSalario(Funcionario.getSalario()+Funcionario.getSalario()*0.05);
            System.out.println("Nome: " + Funcionario.getNome() + " Salario: " + Funcionario.getSalario() + " Bonus: " + Funcionario.getBonus());

        }

    }

}
