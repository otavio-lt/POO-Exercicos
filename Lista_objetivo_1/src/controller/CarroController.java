package controller;

import model.Carro;

import java.util.*;

public class CarroController {
    public static void main(String[] args) {


        // ------Exercicio_1------
        //1_c. Nestes controladores faça:
        //i. Crie duas instâncias de cada classe utilizando um construtor padrão;

        System.out.println("\n\n---------- Exercicio_1 - c_1,c_2,c_3,c_4 ----------\n");

        Carro cr1 = new Carro();
        Carro cr2 = new Carro();

        //ii. Utilize seu conhecimento sobre sobrecarga de métodos e crie duas instâncias de
        //cada classe utilizando um construtor parametrizado por todos os atributos da classe
        //de modelo;

        Carro cr3 = new Carro(20,"porsche","GT3 RS",2017);
        Carro cr4 = new Carro(21,"Fiat","Mobi", 2020);

        //iii. Utilize seu conhecimento sobre sobrecarga de métodos e crie duas instâncias de
        //cada classe utilizando uma variação do construtor parametrizado;

        Carro cr5 = new Carro("subaru","wrx");
        Carro cr6 = new Carro("volkswagen","golf gti");

        //iv. Imprima todos os objetos criados com os construtores, nos itens i, ii e iii,
        //utilizando o método toString();

        System.out.println(cr1);
        System.out.println(cr2);
        System.out.println(cr3);
        System.out.println(cr4);
        System.out.println(cr5);
        System.out.println(cr6);

        System.out.println("\n\n---------- Exercicio_1 - c_5,c_6 ----------\n");

        //v. Agora utilize os métodos setters de cada classe de modelo para alterar o estado de
        //cada objeto na memória RAM;

        cr1.setMarca("A");
        cr1.setModelo("a");
        cr1.setAnoFabricacao(1);

        cr2.setMarca("B");
        cr2.setModelo("b");
        cr2.setAnoFabricacao(2);

        cr3.setMarca("C");
        cr3.setModelo("c");
        cr3.setAnoFabricacao(3);

        cr4.setMarca("D");
        cr4.setModelo("d");
        cr4.setAnoFabricacao(4);

        cr5.setMarca("E");
        cr5.setModelo("e");
        cr5.setAnoFabricacao(5);

        cr6.setMarca("F");
        cr6.setModelo("f");
        cr6.setAnoFabricacao(6);


        //vi. Imprima todos objetos novamente, só que agora, ao invés de utilizar o método
        //toString(), utilize os métodos getters.

        System.out.println("\nMarca: " + cr1.getMarca());
        System.out.println("modelo: " + cr1.getModelo());
        System.out.println("Ano de Fabricacao: " + cr1.getAnoFabricacao());

        System.out.println("\nMarca: " + cr2.getMarca());
        System.out.println("modelo: " + cr2.getModelo());
        System.out.println("Ano de Fabricacao: " + cr2.getAnoFabricacao());

        System.out.println("\nMarca: " + cr3.getMarca());
        System.out.println("modelo: " + cr3.getModelo());
        System.out.println("Ano de Fabricacao: " + cr3.getAnoFabricacao());

        System.out.println("\nMarca: " + cr4.getMarca());
        System.out.println("modelo: " + cr4.getModelo());
        System.out.println("Ano de Fabricacao: " + cr4.getAnoFabricacao());

        System.out.println("\nMarca: " + cr5.getMarca());
        System.out.println("modelo: " + cr5.getModelo());
        System.out.println("Ano de Fabricacao: " + cr5.getAnoFabricacao());

        System.out.println("\nMarca: " + cr6.getMarca());
        System.out.println("modelo: " + cr6.getModelo());
        System.out.println("Ano de Fabricacao: " + cr6.getAnoFabricacao());


        System.out.println("\n\n---------- Exercicio_2 - ----------\n");

        //Nos controladores criados no exercício 1 adicione dois objetos do tipo coleção, um do
        //tipo List, outro do tipo Map;

        List<Carro> FrotaLt = new ArrayList<>();

        Map<Integer, Carro> FrotaMp = new HashMap<>();

        //d. Adicione na coleção todos os objetos criados no exercício 1;

        FrotaLt.add(cr1);
        FrotaLt.add(cr2);
        FrotaLt.add(cr3);
        FrotaLt.add(cr4);
        FrotaLt.add(cr5);
        FrotaLt.add(cr6);

        FrotaMp.put(cr1.getId(),cr1);
        FrotaMp.put(cr2.getId(),cr2);
        FrotaMp.put(cr3.getId(),cr3);
        FrotaMp.put(cr4.getId(),cr4);
        FrotaMp.put(cr5.getId(),cr5);
        FrotaMp.put(cr6.getId(),cr6);

        //e. Imprima os objetos contidos em cada coleção;

        System.out.println("\nColeção do tipo Lista\n" + FrotaLt);

        System.out.println("\nColeção do tipo Map\n" + FrotaMp);

        //f. Ordene a coleção em ordem decrescente, pelo critério id, e a imprima;

        FrotaLt.sort(Comparator.comparing(Carro::getId));
        System.out.println("\nLista ordenada:\n" + FrotaLt);

        //g. Faça uma pesquisa por força bruta na coleção e retorne o objeto de id=3;

        for(Carro carro : FrotaLt){
            if(carro.getId()==3){
                System.out.println("\nResultado da pesquisa (Forca) pelo carro de id=3\n" + carro);
            }
        }

        //h. Faça uma pesquisa binária na coleção e retorne o objeto de id=3.

        FrotaLt.sort(Comparator.comparing(Carro::getId));
        System.out.println("\nResultado da pesquisa (binarySearch) pelo carro de id=3\n");
        System.out.println(FrotaLt.get(Collections.binarySearch(
                FrotaLt,
                new Carro(3,"nao importa o valor","nao importa o valor",0),
                Comparator.comparing(Carro::getId))));
    }
}
