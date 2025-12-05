package model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Fornecimento {

    private LocalDateTime data;
    private Integer quantidade;
    private BigDecimal total;
    private List<Produto> produtos = new ArrayList<>();
    private List<Fornecedor> fornecedors = new ArrayList<>();

    public Fornecimento() {
    }

    public Fornecimento(LocalDateTime data, Integer quantidade, BigDecimal total, List<Produto> produtos, List<Fornecedor> fornecedors) {
        this.data = data;
        this.quantidade = quantidade;
        this.total = total;
        this.produtos = produtos;
        this.fornecedors = fornecedors;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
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

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }

    public List<Fornecedor> getFornecedors() {
        return fornecedors;
    }

    public void setFornecedors(List<Fornecedor> fornecedors) {
        this.fornecedors = fornecedors;
    }

    @Override
    public String toString() {
        return "\nFornecimento{" +
                "data=" + data +
                ", quantidade=" + quantidade +
                ", total=" + total +
                ", produtos=" + produtos +
                ", fornecedors=" + fornecedors +
                '}';
    }
}
