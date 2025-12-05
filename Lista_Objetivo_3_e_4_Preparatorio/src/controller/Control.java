package controller;

import model.*;

import java.math.BigDecimal;
import java.sql.SQLOutput;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Control {
    public static void main(String[] args) {

        //Faça a aplicação realizar um pedido. Um pedido compreende:
        //i. Registrar o Vendedor, os Produtos, e o Carrinho (uma lista de Item);
        //ii. Registrar os detalhes de Pedido, como, número do pedido, total do pedido e a data do
        //pedido;
        //iii. Baixar o estoque de Produto;
        //iv. Imprimir o Pedido com seus detalhes, como, os Itens, o total de cada Item, o total do
        //Pedido, e os demais atributos do Pedido;

        Vendedor Vnd1 = new Vendedor(1L,"Maria_Claudia_Silva","qwedqwd","5555555", BigDecimal.valueOf(1000.0),0.1, Regiao.Sul,null);

        Fornecedor forn1 = new Fornecedor("423423","fornecedor","efmewof","666666",null);

        Produto Danone = new Produto("43244","Danone","Danonao grosso",0,BigDecimal.valueOf(1.0),BigDecimal.valueOf(2.5),List.of(forn1));
        Produto Leite = new Produto("516851","Leite","Leite quente",0,BigDecimal.valueOf(2.0),BigDecimal.valueOf(3.0),List.of(forn1));

        Fornecimento fornecimento1 = new Fornecimento(LocalDateTime.of(2025,10,2,12,30),100,Danone.getPrecoDeCusto().multiply(BigDecimal.valueOf(100)), List.of(Danone),List.of(forn1));
        Fornecimento fornecimento2 = new Fornecimento(LocalDateTime.of(2025,12,4,8,30),100,Leite.getPrecoDeCusto().multiply(BigDecimal.valueOf(100)),List.of(Leite),List.of(forn1));

        Danone.setEstoque(fornecimento1.getQuantidade());
        Leite.setEstoque(fornecimento2.getQuantidade());


        Pedido Pedido_1 = new Pedido("01",LocalDateTime.of(2025,12,5,14,0),BigDecimal.ZERO,Estado.Entregue,Vnd1,null);


        Item Item_1 = new Item(50,Danone.getPrecoDeVenda().multiply(BigDecimal.valueOf(50.0)),Situacao.Ativo,Danone,Pedido_1);
        Item Item_2 = new Item(50,Leite.getPrecoDeVenda().multiply(BigDecimal.valueOf(50.0)),Situacao.Ativo,Leite,Pedido_1);
        List<Item> Carrinho = new ArrayList<>();
        Carrinho.add(Item_1);
        Carrinho.add(Item_2);

        Produto.BaixarEstoque(Carrinho);

        Pedido_1.setItems(Carrinho);

        BigDecimal cont = BigDecimal.ZERO;
        for (Item itens : Carrinho){
            cont = cont.add(itens.getTotal());
        }
        Pedido_1.setTotal(cont);

        System.out.println("Pedido_1:");
        System.out.print(Pedido_1);


        System.out.println("\n\nEstoque atual:");
        System.out.println(Danone + "\n" + Leite);

        List<Item> Carrinho_2 = new ArrayList<>();

        //Faça a aplicação realizar outro pedido, no mesmo formato, variando apenas a quantidade
        //de cada Item;

        Pedido Pedido_2 = new Pedido("02",LocalDateTime.of(2025,12,04,12,0),BigDecimal.ZERO,Estado.Entregue,Vnd1,null);

        Item Item_3 = new Item(30,Danone.getPrecoDeVenda().multiply(BigDecimal.valueOf(30.0)),Situacao.Ativo,Danone,Pedido_2);
        Item Item_4 = new Item(30,Leite.getPrecoDeVenda().multiply(BigDecimal.valueOf(30.0)),Situacao.Ativo,Leite,Pedido_2);

        Carrinho_2.add(Item_3);
        Carrinho_2.add(Item_4);

        Produto.BaixarEstoque(Carrinho_2);

        System.out.println("\n\nEstoque atual:");
        System.out.println(Danone + "\n" + Leite);

        Pedido_2.setItems(Carrinho_2);

        cont = BigDecimal.ZERO;
        for (Item itens : Carrinho_2){
            cont = cont.add(itens.getTotal());
        }
        Pedido_2.setTotal(cont);

        System.out.println("\nPedido_2:");
        System.out.print(Pedido_2);

        //Faça a aplicação registrar os dois pedidos (os realizados nos itens c e d) em uma coleção de
        //pedidos;

        List<Pedido> Pedidos = new ArrayList<>();
        Pedidos.add(Pedido_1);
        Pedidos.add(Pedido_2);

        //Faça o programa imprimir o Relatório de Vendas, isto é, todos os pedidos realizados, bem
        //como, o total de vendas;

        cont = BigDecimal.ZERO;
        BigDecimal cont2 = BigDecimal.ZERO;

        for (Pedido pedido : Pedidos){
            cont = cont.add(pedido.getTotal());
            cont2 = cont2.add(BigDecimal.valueOf(1));
        }

        System.out.println("\n\n\nRelatorio de Vendas");
        System.out.print("Quantidade de Pedidos:" + cont2 + ", Valor total:" + cont + "\n" + "Pedidos:\n"  + Pedidos);

        //Faça o programa realizar a entrada de produtos no estoque. Garanta que o programa registre,
        //o Fornecedor, o Fornecimento, e o Produto, bem como, atualize o estoque. Imprima a nova
        //posição de estoque;

        System.out.println("\n\nEstoque atual:");
        System.out.println(Danone + "\n" + Leite);

        System.out.print("\nAdicionar estoque");

        Fornecimento fornecimento3 = new Fornecimento(LocalDateTime.of(2025,10,2,12,30),100,Danone.getPrecoDeCusto().multiply(BigDecimal.valueOf(100)), List.of(Danone),List.of(forn1));
        Fornecimento fornecimento4 = new Fornecimento(LocalDateTime.of(2025,12,4,8,30),100,Leite.getPrecoDeCusto().multiply(BigDecimal.valueOf(100)),List.of(Leite),List.of(forn1));

        Danone.setEstoque(Danone.getEstoque()+fornecimento3.getQuantidade());
        Leite.setEstoque(Leite.getEstoque()+fornecimento4.getQuantidade());

        System.out.println("\n\nEstoque atual:");
        System.out.println(Danone + "\n" + Leite);

        //Faça o programa registrar os fornecimentos em uma coleção de Fornecimento. Depois, faça
        //o programa imprimir o Relatório de Fornecimentos, isto é, todos os fornecimentos
        //realizados, bem como, o total fornecido;

        List<Fornecimento> fornecimentos = new ArrayList<>();
        fornecimentos.add(fornecimento1);
        fornecimentos.add(fornecimento2);
        fornecimentos.add(fornecimento3);
        fornecimentos.add(fornecimento4);

       long quant1= 0;
       cont = BigDecimal.ZERO;

        for (Fornecimento fornecimento : fornecimentos){
            quant1 += 1;
            cont = cont.add(fornecimento.getTotal());
        }

        System.out.println("\n\nRelatorio de Fornecimento");
        System.out.println("Quantidade de fornecimento:" + quant1 + ", Valor total:" + cont);
        System.out.println("Lista de fornecimento: \n" + fornecimentos);

        //Crie uma classe de Exceção, a classe EstoqueInsuficiente, que emita a seguinte mensagem
        //de exceção “Estoque Insuficiente”, e faça o programa lançar essa exceção, ao baixar o
        //estoque, toda vez que a quantidade de produto for insuficiente.

        Carrinho.clear();

        Pedido Pedido_3 = new Pedido("03",LocalDateTime.of(2025,12,5,14,0),BigDecimal.ZERO,Estado.Entregue,Vnd1,null);

        Item Item_5 = new Item(200,Danone.getPrecoDeVenda().multiply(BigDecimal.valueOf(200.0)),Situacao.Ativo,Danone,Pedido_3);
        Item Item_6 = new Item(200,Leite.getPrecoDeVenda().multiply(BigDecimal.valueOf(200.0)),Situacao.Ativo,Leite,Pedido_3);

        Carrinho.add(Item_5);
        Carrinho.add(Item_6);

        Pedido_3.setItems(Carrinho_2);

        System.out.println("\n\n");

        try{
            Produto.BaixarEstoqueComExeption(Carrinho);
        } catch (RuntimeException estoqueInsuficiente){
            System.out.println(estoqueInsuficiente.getMessage());
        }finally { //sempre apresenta o estoque atualizado
            System.out.println("Estoque atualizado:");
            Carrinho_2.forEach(i -> System.out.print(i.getProduto()));
            System.out.println();
        }

    }
}
