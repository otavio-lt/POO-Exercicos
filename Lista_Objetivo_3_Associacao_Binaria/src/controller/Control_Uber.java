package controller;

import model.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;

public class Control_Uber {
    public static void main(String[] args) {

        //e. Para o diagrama Usuário-Corrida-Motorista-Veiculo (uma espécie de Uber):

        //a. Faça o programa realizar duas corridas para o mesmo usuário, com um mesmo
        //motorista e veículo;

        Usuario User1 = new Usuario("qweqweqwe","123123","batata");

        Motorista Mot1 = new Motorista("Cleber","qweqwe","123123123",null);

        Veiculo Vl1 = new Veiculo("awdaw","qweqwe","Fiat","UNO",2022,Mot1);

        Mot1.setVeiculo(Vl1);

        Corrida CR1 = new Corrida(BigDecimal.valueOf(25.0),FormaDePagamento.pix,Situacao.Em_Andamento, LocalDateTime.of(2025,10,11,17,30),LocalDateTime.of(2025,10,11,17,50),User1,Mot1);
        Corrida CR2 = new Corrida(BigDecimal.valueOf(30.0),FormaDePagamento.cartaoDeCredito,Situacao.Fatura,LocalDateTime.of(2022,5,1,14,0),LocalDateTime.of(2022,5,1,14,20),User1,Mot1);

        User1.getCorridas().add(CR1);
        User1.getCorridas().add(CR2);

        Mot1.getCorridas().add(CR1);
        Mot1.getCorridas().add(CR2);

        //b. Faça o programa imprimir todas as corridas por usuário, em ordem
        //decrescente, pelo critério valor da corrida;

        System.out.println("\nCorridas do usuario");
        User1.getCorridas().sort(Comparator.comparing(Corrida::getValor).reversed());
        System.out.println("\n" + User1.getCorridas() + "\n");

        //c. Faça o programa imprimir todas as corridas por motorista, em ordem
        //crescente, pelo critério data de início da corrida;

        System.out.println("\nCorridas do Motorista");
        Mot1.getCorridas().sort(Comparator.comparing(Corrida::getDataInicio));
        System.out.println("\n" +  Mot1.getCorridas() + "\n");


        //d. Faça o programa imprimir o valor total de todas as corridas realizadas por
        //motorista, e imprima os dados do motorista e o valor calculado.

        BigDecimal contValor = BigDecimal.ZERO;

        for (Corrida Corrida : Mot1.getCorridas()){
            contValor = contValor.add(Corrida.getValor());
        }

        System.out.println("Valor total por motorista");
        System.out.println(Mot1 + " Valor total das corridas:" + contValor);


    }
}
