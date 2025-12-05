package controller;

import model.Empresa;
import model.Funcionario;

import java.time.LocalDate;
import java.util.Comparator;

public class Control_Empresa_Funcionario {
    public static void main(String[] args) {


        //. Para o diagrama Empresa-Funcionário:
        //a. Crie um objeto da classe Empresa e dois objetos da classe Funcionário, e insira
        //valores válidos em seus atributos;
        //b. Adicione todos os funcionários na empresa;
        //c. Imprima a lista de funcionários em ordem crescente, critério nome.


        Empresa emp1 = new Empresa("1253515","nome_emp","nome_fantasia");

        Funcionario fun1 = new Funcionario(1,"111.111.111.11","ZZZ","Sobrenome", LocalDate.of(1971,02,17));
        Funcionario fun2 = new Funcionario(2,"222.222.222.22","AAA","Sobrenome", LocalDate.of(1970,01,13));

        emp1.getFuncionarios().add(fun1);
        emp1.getFuncionarios().add(fun2);

        emp1.getFuncionarios().sort(Comparator.comparing(Funcionario::getNome));
        System.out.println(emp1);

    }
}
