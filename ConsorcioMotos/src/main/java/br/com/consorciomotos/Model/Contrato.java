
package br.com.consorciomotos.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Contrato {

    private Long id;
    private Long clienteId;
    private Long motoId;
    private LocalDate dataContrato;
    private BigDecimal valorMoto;
    private int quantidadeParcelas;
    private BigDecimal valorParcela;
    private BigDecimal valorTotal;
    private int diaVencimento;
    private String status;
    private String observacao;

    public Contrato(
            Long clienteId,
            Long motoId,
            LocalDate dataContrato,
            BigDecimal valorMoto,
            int quantidadeParcelas,
            BigDecimal valorParcela,
            BigDecimal valorTotal,
            int diaVencimento,
            String status,
            String observacao) {

        this.clienteId = clienteId;
        this.motoId = motoId;
        this.dataContrato = dataContrato;
        this.valorMoto = valorMoto;
        this.quantidadeParcelas = quantidadeParcelas;
        this.valorParcela = valorParcela;
        this.valorTotal = valorTotal;
        this.diaVencimento = diaVencimento;
        this.status = status;
        this.observacao = observacao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Long getMotoId() {
        return motoId;
    }

    public void setMotoId(Long motoId) {
        this.motoId = motoId;
    }

    public LocalDate getDataContrato() {
        return dataContrato;
    }

    public void setDataContrato(LocalDate dataContrato) {
        this.dataContrato = dataContrato;
    }

    public BigDecimal getValorMoto() {
        return valorMoto;
    }

    public void setValorMoto(BigDecimal valorMoto) {
        this.valorMoto = valorMoto;
    }

    public int getQuantidadeParcelas() {
        return quantidadeParcelas;
    }

    public void setQuantidadeParcelas(int quantidadeParcelas) {
        this.quantidadeParcelas = quantidadeParcelas;
    }

    public BigDecimal getValorParcela() {
        return valorParcela;
    }

    public void setValorParcela(BigDecimal valorParcela) {
        this.valorParcela = valorParcela;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public int getDiaVencimento() {
        return diaVencimento;
    }

    public void setDiaVencimento(int diaVencimento) {
        this.diaVencimento = diaVencimento;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
}
