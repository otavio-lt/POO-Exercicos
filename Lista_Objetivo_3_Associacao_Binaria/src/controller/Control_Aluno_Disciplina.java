package controller;

import model.Aluno;
import model.Disciplina;

import java.util.Comparator;

public class Control_Aluno_Disciplina {
    public static void main(String[] args) {

    //c. Para o diagrama Aluno-Disciplina:
        //a. Crie dois objetos de cada classe, e insira valores válidos em seus atributos;
        //b. Matricule cada um dos alunos nas duas disciplinas.
        //c. Imprima o relatório de disciplinas por aluno, em ordem crescente, critério nome
        //da disciplina.

        Aluno al1 = new Aluno(15487,"Nome_1","sobrenome_1");
        Aluno al2 = new Aluno(32659,"Nome_2","Sobrenome_2");

        Disciplina ds1 = new Disciplina(11,"POO");
        Disciplina ds2 = new Disciplina(22,"Banco de dados");

        al1.getDisciplina().add(ds1);
        al1.getDisciplina().add(ds2);
        al2.getDisciplina().add(ds1);
        al2.getDisciplina().add(ds2);

        al1.getDisciplina().sort(Comparator.comparing(Disciplina::getNome));
        al2.getDisciplina().sort(Comparator.comparing(Disciplina::getNome));

        System.out.print("|--------- Relatoria de disciplis por aluno ---------|");
        System.out.println(al1 + "\n" + al2);




    }
}
