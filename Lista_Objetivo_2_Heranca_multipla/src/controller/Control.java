package controller;

import model.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Control {
    public static void main(String[] args) {

        System.out.println("\n|----------------- Exercicio_1 -----------------|\n");

        System.out.println("\n|----------------- Exercicio_1 - A,B,C,D,E -----------------|\n");

        //a) Interprete o diagrama de classes abaixo na tecnologia Java;
        //b) Organize o projeto em camadas MVC;
        //c) Crie seis instâncias de cada classe do diagrama (das possíveis) com valores válidos para
        //os seus atributos. Imprima estes objetos e verifique o resultado;
        //d) Crie as coleções necessárias para representar os tipos de dados que podem ser
        //manipulados neste sistema;
        //e) Insira os objetos criados no item c nas coleções criadas no item d. Imprima estas coleções;


        Gerente g1 = new Gerente("gerente 1",20_000.0,"ALUP11",1000);
        Gerente g2 = new Gerente("gerente 2",20_000.0,"ALUP11",2000);
        Gerente g3 = new Gerente("gerente 3",10_000.0,"ALUP11",3000);
        Gerente g4 = new Gerente("gerente 4",8_000.0,"ALUP11",4000);
        Gerente g5 = new Gerente("gerente 5",6_000.0,"ALUP11",5000);
        Gerente g6 = new Gerente("gerente 6",6_000.0,"ALUP11",6000);

        System.out.println("\n|----------------- Gerentes -----------------|\n");
        System.out.print(g1 + "\n"+ g2 + "\n" + g3 + "\n" + g4 + "\n" + g5 + "\n" + g6 + "\n");

        Funcionario d1 = new Desenvolvedor("desenvolvedor 1",5_000.0);
        Funcionario d2 = new Desenvolvedor("desenvolvedor 2",5_500.0);
        Funcionario d3 = new Desenvolvedor("desenvolvedor 3",5_600.0);
        Funcionario d4 = new Desenvolvedor("desenvolvedor 4",5_700.0);
        Funcionario d5 = new Desenvolvedor("desenvolvedor 5",5_800.0);
        Funcionario d6 = new Desenvolvedor("desenvolvedor 6",5_900.0);

        System.out.println("\n|----------------- Desenvolvedores -----------------|\n");
        System.out.print(d1 + "\n" + d2 + "\n" + d3 + "\n" + d4 + "\n" + d5 + "\n" + d6 + "\n");


        Cliente c1 = new Cliente("cliente","1","ALUP11",100);
        Cliente c2 = new Cliente("cliente","2","ALUP11",200);;
        Cliente c3 = new Cliente("cliente","3","ALUP11",300);;
        Cliente c4 = new Cliente("cliente","4","ALUP11",6000);;
        Cliente c5 = new Cliente("cliente","5","ALUP11",6000);;
        Cliente c6 = new Cliente("cliente","6","ALUP11",600);;

        System.out.println("\n|----------------- Clientes -----------------|\n");
        System.out.print(c1 + "\n" + c2 + "\n" + c3 + "\n" + c4 + "\n" + c5 + "\n" + c6 + "\n");

        List<Funcionario> Funcionarios = new ArrayList<Funcionario>();

        Funcionarios.add(g1);
        Funcionarios.add(g2);
        Funcionarios.add(g3);
        Funcionarios.add(g4);
        Funcionarios.add(g5);
        Funcionarios.add(g6);

        Funcionarios.add(d1);
        Funcionarios.add(d2);
        Funcionarios.add(d3);
        Funcionarios.add(d4);
        Funcionarios.add(d5);
        Funcionarios.add(d6);

        List<Investidor> Investidores = new ArrayList<Investidor>();

        Investidores.add(g1);
        Investidores.add(g2);
        Investidores.add(g3);
        Investidores.add(g4);
        Investidores.add(g5);
        Investidores.add(g6);

        Investidores.add(c1);
        Investidores.add(c2);
        Investidores.add(c3);
        Investidores.add(c4);
        Investidores.add(c5);
        Investidores.add(c6);

        System.out.println("\n|----------------- Funcionarios -----------------|\n");

        for (Funcionario Funcionario : Funcionarios){
            System.out.println(Funcionario);
        }

        System.out.println("\n|----------------- Investidores -----------------|\n");

        for (Investidor Investidor : Investidores){

            System.out.println(Investidor);

        }

        System.out.println("\n|----------------- Exercicio_1 - F,G -----------------|\n");

        //f) A partir das coleções criadas no item d liste todos os funcionários cadastrados, ordenandoos pelo salário, em ordem decrescente;
        //g) A partir das coleções criadas no item d liste todos os clientes cadastrados, ordenando-os
        //pela quantidade de cotas, em ordem decrescente;

        Funcionarios.sort(Comparator.comparing(Funcionario::getSalario).reversed());
        for (Funcionario Funcionario : Funcionarios){
            System.out.println(Funcionario);
        }

        System.out.println("");

        Investidores.sort(Comparator.comparing(Investidor::getQdeCotas).reversed());
        for (Investidor investidor:Investidores){
            if (investidor instanceof Cliente){
            System.out.println(investidor);}
        }

        System.out.println("\n|----------------- Exercicio_1 - H,i,J -----------------|\n");

        //h) A partir das coleções criadas no item d liste todos os investidores cadastrados, ordenandoos pela quantidade de cotas, em ordem decrescente;
        //i) A partir das coleções criadas no item d faça a aplicação imprimir os funcionários com o
        //maior salário;
        //j) A partir das coleções criadas no item d faça a aplicação imprimir os investidores com o
        //maior número de cotas.


        Investidores.sort(Comparator.comparing(Investidor::getQdeCotas).reversed());
        for (Investidor investidor : Investidores){
            System.out.print(investidor + "\n");
        }

        Funcionario max_salario = Collections.max(Funcionarios,Comparator.comparing(Funcionario::getSalario));
        for (Funcionario Funcionario : Funcionarios){
            if (Funcionario.getSalario() >= max_salario.getSalario()){
                System.out.print("\n" + Funcionario);
            }
        }

        System.out.println("");

        Investidor max_cotas = Collections.max(Investidores,Comparator.comparing(Investidor::getQdeCotas));
        for (Investidor Investidor : Investidores){
            if (Investidor.getQdeCotas() >= max_cotas.getQdeCotas()){
                System.out.print("\n" + Investidor);
            }
        }

    }
}
