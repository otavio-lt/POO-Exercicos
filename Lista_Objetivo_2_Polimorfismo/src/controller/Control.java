package controller;

import model.Animal;
import model.Cachorro;
import model.Passaro;
import model.Peixe;

import java.util.ArrayList;
import java.util.List;

public class Control {
    public static void main(String[] args) {

        System.out.println("\n|------------ Exercicio_1 ------------|");

        System.out.println("\n|------------ Exercicio_1 - A,B ------------|");

        //a) Interprete o diagrama das classes abaixo na tecnologia Java e organize o projeto em
        //camadas MVC.
        //b) Crie três instâncias de cada classe do diagrama (das possíveis), com valores válidos para
        //os seus atributos. Insira-os em uma coleção do tipo List e os imprima.

        Animal pe1 = new Peixe();
        Animal pe2 = new Peixe(2.0,1.0);
        Animal pe3 = new Peixe(3.0,3.0,3.0);

        Animal ca1 = new Cachorro();
        Animal ca2 = new Cachorro(8.0,1.0);
        Animal ca3 = new Cachorro(1.0,1.0);

        Animal pa1 = new Passaro();
        Animal pa2 = new Passaro(5.0,0.0);
        Animal pa3 = new Passaro(1.0,1.0,1.0);


        List<Animal> Animais = new ArrayList<Animal>();

        Animais.add(pe1);
        Animais.add(pe2);
        Animais.add(pe3);

        Animais.add(ca1);
        Animais.add(ca2);
        Animais.add(ca3);

        Animais.add(pa1);
        Animais.add(pa2);
        Animais.add(pa3);

        System.out.print("\n" + Animais);


        System.out.println("\n|------------ Exercicio_1 - C,D,E ------------|");

        //c) Percorra a coleção e faça com que os personagens sejam posicionados nas coordenadas
        //(2, 2), os desenhe e imprima-os;
        //d) Reposicione os personagens que pertençam a classe Cachorro, nas coordenadas (8, 8), os
        //desenhe e imprima-os;
        //e) Reposicione os personagens que pertençam as classes Peixe e Passaro, nas coordenadas
        //(5, 5, 5), os desenhe e imprima-os.


        for (Animal animal : Animais){
            if (animal instanceof Passaro){
                ((Passaro) animal).mover3D(2.0,2.0,0.0);
                animal.desenha();
            }
            if (animal instanceof Peixe){
                ((Peixe) animal).mover3D(2.0,2.0,0.0);
                animal.desenha();
            }
            if (animal instanceof Cachorro){
                animal.mover(2.0,2.0);
                animal.desenha();
            }
        }
        System.out.print("\n" + Animais);

        System.out.println("");

        for (Animal animal : Animais){
            if (animal instanceof Cachorro){
                animal.mover(8.0,8.0);
                animal.desenha();
                System.out.println(animal);
            }
        }

        System.out.println("");

        for (Animal animal : Animais){

            if (animal instanceof Passaro){
                ((Passaro) animal).mover3D(5.0,5.0,5.0);
                animal.desenha();
                System.out.println(animal);
            }
            if (animal instanceof Peixe){
                ((Peixe) animal).mover3D(5.0,5.0,5.0);
                animal.desenha();
                System.out.println(animal);
            }
        }





    }
}
