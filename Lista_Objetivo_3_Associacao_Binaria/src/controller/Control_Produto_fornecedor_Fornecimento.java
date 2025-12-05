package controller;

import model.Fornecedor;
import model.Fornecimento;
import model.Produto;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Control_Produto_fornecedor_Fornecimento {
    public static void main(String[] args) {

        //Para o diagrama Produto-Fornecedor-Fornecimento:

        //a. Faça o programa registrar dois fornecimentos, cada fornecimento para um
        //produto diferente;

        Fornecedor Fr1 = new Fornecedor(1231351,"Matador de passarinho","Skylab","qwdqwd","555555",null);

        Produto Pr1 = new Produto("21212","Danone","Danonao grosso",500, BigDecimal.valueOf(1.0),BigDecimal.valueOf(5.0), List.of(Fr1));
        Produto Pr2 = new Produto("5555","awdawd","efefe",100,BigDecimal.valueOf(1.0),BigDecimal.valueOf(2.0),List.of(Fr1));

        Fornecimento Fn1 = new Fornecimento(LocalDateTime.of(2025,12,5,8,30),3,Pr1.getPrecoDeCusto().multiply(BigDecimal.valueOf(100)),Fr1,Pr1);
        Fornecimento Fn2 = new Fornecimento(LocalDateTime.of(2025,4,5,12,30),3,Pr2.getPrecoDeCusto().multiply(BigDecimal.valueOf(500)),Fr1,Pr2);


        //b. Imprima o relatório de fornecimentos (todos os fornecimentos realizados),
        //contendo, os dados do produto, os dados do fornecedor, o total de cada
        //fornecimento, e o total de todos os fornecimentos;

        List<Fornecimento> fornecimentos = Arrays.asList(Fn1,Fn2);
        BigDecimal conte = BigDecimal.ZERO;
        for (Fornecimento fornecimento : fornecimentos){
            conte = conte.add(fornecimento.getTotal());
        }
        System.out.println("Relatorio de Fornecimento");
        System.out.println(fornecimentos);
        System.out.println("Total de fornecimentos= "
                + NumberFormat.getCurrencyInstance().format(conte));



    }
}
