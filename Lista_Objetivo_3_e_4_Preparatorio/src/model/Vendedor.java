package model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Vendedor extends Funcionario{

    private double TaxaDeComissao;
    private Regiao regiao;
    private List<Pedido> pedidos = new ArrayList<>();

    public Vendedor(double taxaDeComissao, Regiao regiao, List<Pedido> pedidos) {
        TaxaDeComissao = taxaDeComissao;
        this.regiao = regiao;
        this.pedidos = pedidos;
    }

    public Vendedor(Long matricula, String nomeCompleto, String email, String telefone, BigDecimal salario, double taxaDeComissao, Regiao regiao, List<Pedido> pedidos) {
        super(matricula, nomeCompleto, email, telefone, salario);
        TaxaDeComissao = taxaDeComissao;
        this.regiao = regiao;
        this.pedidos = pedidos;
    }

    public double getTaxaDeComissao() {
        return TaxaDeComissao;
    }

    public void setTaxaDeComissao(double taxaDeComissao) {
        TaxaDeComissao = taxaDeComissao;
    }

    public Regiao getRegiao() {
        return regiao;
    }

    public void setRegiao(Regiao regiao) {
        this.regiao = regiao;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    @Override
    public String toString() {
        return "\nVendedor{" +
                "TaxaDeComissao=" + TaxaDeComissao +
                ", regiao=" + regiao +
                ", pedidos=" + pedidos +
                ", matricula=" + matricula +
                ", nomeCompleto='" + nomeCompleto + '\'' +
                ", email='" + email + '\'' +
                ", telefone='" + telefone + '\'' +
                ", salario=" + salario +
                '}';
    }
}
