package controller;

import model.*;
import org.w3c.dom.ls.LSInput;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Control {
    public static void main(String[] args) {


        System.out.println("\n|------------ Exercicio_1 ------------|");

        //a. Crie um projeto Java na arquitetura de software MVC;
        //b. Interprete os diagramas de classes apresentados na Figura anexa (página 2);
        //c. Crie 3 instâncias de cada classe (das possíveis de criar instâncias), insira valores válidos
        //nos atributos dessas instâncias, e imprima esses objetos;
        //d. Crie as coleções necessárias para expressar as contas registradas no sistema, bem como, os
        //associados, depois imprima essas coleções;


        System.out.print("\n|------------ Exercicio_1 - A,B,C,D ------------|");


        Conta cp1 = new Conta_Poupanca(0.0);
        Conta cp2 = new Conta_Poupanca(1200.0);
        Conta cp3 = new Conta_Poupanca(2200.0);

        System.out.print("\n\n|------------ Conta_Poupanca ------------|");
        System.out.print("" + cp1 + cp2 + cp3);


        Conta_Corrente cc1 = new Conta_Corrente(0.0);
        Conta_Corrente cc2 = new Conta_Corrente(2100.0);
        Conta_Corrente cc3 = new Conta_Corrente(2200.0);

        System.out.print("\n\n|------------ Conta_Corrente ------------|");
        System.out.print("" + cc1 + cc2 + cc3);


        Cliente cl1 = new Cliente(10,"mario");
        Cliente cl2 = new Cliente(20,"Zelda");
        Cliente cl3 = new Cliente(30,"Pokemon");

        System.out.print("\n\n|------------ Cliente ------------|");
        System.out.print("" + cl1 + cl2 + cl3);



        List<Conta> Contas = new ArrayList<Conta>();

        Contas.add(cp1);
        Contas.add(cp2);
        Contas.add(cp3);

        Contas.add(cc1);
        Contas.add(cc2);
        Contas.add(cc3);

        System.out.println("\n\n|------------ Contas ------------|");
        System.out.print(Contas);


        List<Associado> Associados = new ArrayList<Associado>();

        Associados.add(cl1);
        Associados.add(cl2);
        Associados.add(cl3);

        Associados.add(cc1);
        Associados.add(cc2);
        Associados.add(cc3);

        System.out.println("\n\n|------------ Associados ------------|");
        System.out.print(Associados);


        System.out.print("\n|------------ Exercicio_1 - E,F ------------|");

        //e. Movimente, pelo menos, uma conta poupança, realizando as seguintes operações: depósito
        //de R$ 1.000,00; atualização monetária de 5%; saque de R$ 1000,00. Imprima o objeto;
        //f. Movimente, pelo menos, uma conta corrente, realizando as seguintes operações: depósito
        //R$ 1.000,00; atualização monetária de 10%; saque de R$ 1000,00. Imprima o objeto;

        System.out.println("\n\n|------------ movimentacao na conta ------------|");
        cp1.deposita(1000.0);
        cp1.atualizar(0.05);
        cp1.saca(1000.0);
        System.out.println(cp1);

        cc1.deposita(1000.0);
        cc1.atualizar(0.1);
        cc1.saca(1000.0);
        System.out.println(cc1);

        System.out.print("\n|------------ Exercicio_1 - G,H ------------|");

        //g. Faça com que cada associado tenha as seguintes quantidades de cotas, nessa ordem: 100,
        //400, 600, 300, 600, 600, e imprima a coleção de associados;
        //h. A partir das coleções, imprima todos os associados, ordenados pelo critério de número de
        //cotas, em ordem decrescente. E faça o programa calcular e imprimir os associados com o
        //maior número de cotas no sistema;



        cl1.setQdeCotas(100);
        cl2.setQdeCotas(400);
        cl3.setQdeCotas(600);
        cc1.setQdeCotas(300);
        cc2.setQdeCotas(600);
        cc3.setQdeCotas(600);

        System.out.println("\n\n|------------ Associados ------------|");
        System.out.print(Associados);

        System.out.println("\n\n|------------ Associados com mais cotas ------------|");

        Associados.sort(Comparator.comparing(Associado::getQdeCotas).reversed());

        Associado max_a = Collections.max(Associados,Comparator.comparing(Associado::getQdeCotas));

        for (Associado associado : Associados){
            if (associado.getQdeCotas() >= max_a.getQdeCotas()){
                System.out.print(associado);
            }
        }

        System.out.print("\n|------------ Exercicio_1 - I ------------|");

        //i. A partir das coleções, imprima todas as contas cadastradas no sistema, ordenadas pelo
        //critério saldo, em ordem decrescente. E, imprima todos associados que seja do tipo
        //Associado e possua conta cadastrada no sistema, em qualquer ordem. Também faça o
        //programa imprimir a lista de contas com maior saldo bancário


        Contas.sort(Comparator.comparing(Conta ::getSaldo).reversed());
        System.out.println("\n\n|------------ Contas ------------|");
        System.out.print(Contas);

        System.out.println("\n\n|------------ Contas com maior saldo ------------|");
        Conta max_c = Collections.max(Contas,Comparator.comparing(Conta::getSaldo));
        for (Conta conta : Contas){
            if (conta.getSaldo() >= max_c.getSaldo()){
                System.out.print(conta);
            }

        }

        System.out.println("\n\n|------------ Associados com Conta ------------|");
        for (Associado associado:Associados){
            if (associado instanceof Conta){
                System.out.print(associado);
            }
        }

    }
}
