package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private String numero;
    private LocalDateTime data;
    private BigDecimal total;
    private Estado estado;
    private Vendedor vendedor;
    private List<Item> items = new ArrayList<>();

    public Pedido() {
    }

    public Pedido(String numero, LocalDateTime data, BigDecimal total, Estado estado, Vendedor vendedor, List<Item> items) {
        this.numero = numero;
        this.data = data;
        this.total = total;
        this.estado = estado;
        this.vendedor = vendedor;
        this.items = items;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }

    public void setVendedor(Vendedor vendedor) {
        this.vendedor = vendedor;
    }

    @Override
    public String toString() {
        return "\nPedido{" +
                "numero='" + numero + '\'' +
                ", data=" + data +
                ", total=" + total +
                ", estado=" + estado +
                ", vendedor=" + vendedor +
                ", items=" + items +
                '}';
    }
}
