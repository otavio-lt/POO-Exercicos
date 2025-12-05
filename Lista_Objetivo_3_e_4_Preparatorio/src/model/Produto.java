package model;

import exeption.EstoqueInsuficiente;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Produto {

    private String sku;
    private String nome;
    private String descricao;
    private Integer estoque;
    private BigDecimal precoDeCusto;
    private BigDecimal precoDeVenda;
    private List<Fornecedor> fornecedors = new ArrayList<>();

    public Produto() {
    }

    public Produto(String sku, String nome, String descricao, Integer estoque, BigDecimal precoDeCusto, BigDecimal precoDeVenda, List<Fornecedor> fornecedors) {
        this.sku = sku;
        this.nome = nome;
        this.descricao = descricao;
        this.estoque = estoque;
        this.precoDeCusto = precoDeCusto;
        this.precoDeVenda = precoDeVenda;
        this.fornecedors = fornecedors;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }

    public BigDecimal getPrecoDeCusto() {
        return precoDeCusto;
    }

    public void setPrecoDeCusto(BigDecimal precoDeCusto) {
        this.precoDeCusto = precoDeCusto;
    }

    public BigDecimal getPrecoDeVenda() {
        return precoDeVenda;
    }

    public void setPrecoDeVenda(BigDecimal precoDeVenda) {
        this.precoDeVenda = precoDeVenda;
    }

    public List<Fornecedor> getFornecedors() {
        return fornecedors;
    }

    public void setFornecedors(List<Fornecedor> fornecedors) {
        this.fornecedors = fornecedors;
    }

    public static void BaixarEstoque (List<Item> Carrinho){

        Carrinho.forEach(item -> {
           if (item.getProduto().getEstoque()>= item.getQuantidade()){
               item.getProduto().setEstoque(item.getProduto().getEstoque()-item.getQuantidade());
           }
           else{
               System.out.println("Estoque insuficiente - Produto: " + item.getProduto());
           }
        });

    }

    public static void BaixarEstoqueComExeption (List<Item> Carrinho) throws EstoqueInsuficiente {

        Carrinho.forEach(item -> {
            if (item.getProduto().getEstoque()>= item.getQuantidade()){
                item.getProduto().setEstoque(item.getProduto().getEstoque()-item.getQuantidade());
            }
            else{
                throw new EstoqueInsuficiente("Estoque insuficiente - Produto: " + item.getProduto());
            }
        });

    }


    @Override
    public String toString() {
        return "Produto{" +
                "sku='" + sku + '\'' +
                ", nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", estoque=" + estoque +
                ", precoDeCusto=" + precoDeCusto +
                ", precoDeVenda=" + precoDeVenda +
                '}';
    }
}
