package model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Corrida {

    private BigDecimal valor;
    private FormaDePagamento formaDePagamento;
    private Situacao situacao;
    private LocalDateTime dataInicio;
    private LocalDateTime DataFinal;
    private Usuario usuario;
    private Motorista motorista;


    public Corrida() {
    }

    public Corrida(BigDecimal valor, FormaDePagamento formaDePagamento, Situacao situacao, LocalDateTime dataInicio, LocalDateTime dataFinal, Usuario usuario, Motorista motorista) {
        this.valor = valor;
        this.formaDePagamento = formaDePagamento;
        this.situacao = situacao;
        this.dataInicio = dataInicio;
        DataFinal = dataFinal;
        this.usuario = usuario;
        this.motorista = motorista;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDateTime getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDateTime dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDateTime getDataFinal() {
        return DataFinal;
    }

    public void setDataFinal(LocalDateTime dataFinal) {
        DataFinal = dataFinal;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Motorista getMotorista() {
        return motorista;
    }

    public void setMotorista(Motorista motorista) {
        this.motorista = motorista;
    }

    public FormaDePagamento getFormaDePagamento() {
        return formaDePagamento;
    }

    public void setFormaDePagamento(FormaDePagamento formaDePagamento) {
        this.formaDePagamento = formaDePagamento;
    }

    public Situacao getSituacao() {
        return situacao;
    }

    public void setSituacao(Situacao situacao) {
        this.situacao = situacao;
    }

    @Override
    public String toString() {
        return "\nCorrida{" +
                "valor=" + valor +
                ", formaDePagamento=" + formaDePagamento +
                ", situacao=" + situacao +
                ", dataInicio=" + dataInicio +
                ", DataFinal=" + DataFinal +
                ", usuario=" + usuario +
                ", motorista=" + motorista +
                '}';
    }
}
