package model;

import java.math.BigDecimal;

public class Item {

    private Integer quantidade;
    private BigDecimal total;
    private Situacao situacao;
    private Produto produto;
    private Pedido pedido;

    public Item() {
    }

    public Item(Integer quantidade, BigDecimal total, Situacao situacao, Produto produto, Pedido pedido) {
        this.quantidade = quantidade;
        this.total = total;
        this.situacao = situacao;
        this.produto = produto;
        this.pedido = pedido;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public Situacao getSituacao() {
        return situacao;
    }

    public void setSituacao(Situacao situacao) {
        this.situacao = situacao;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public String toString() {
        return "\nItem{" +
                "quantidade=" + quantidade +
                ", total=" + total +
                ", situacao=" + situacao +
                ", produto=" + produto +
                '}';
    }
}
