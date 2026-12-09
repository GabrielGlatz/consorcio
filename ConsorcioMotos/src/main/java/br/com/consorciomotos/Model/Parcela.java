
package br.com.consorciomotos.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Parcela {

    private Long id;
    private Long contratoId;
    private int numero;
    private LocalDate dataVencimento;
    private BigDecimal valor;
    private String status;

    public Parcela(Long contratoId, int numero,
                   LocalDate dataVencimento,
                   BigDecimal valor, String status) {

        this.contratoId = contratoId;
        this.numero = numero;
        this.dataVencimento = dataVencimento;
        this.valor = valor;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getContratoId() { return contratoId; }
    public void setContratoId(Long contratoId) {
        this.contratoId = contratoId;
    }

    public int getNumero() { return numero; }
    public void setNumero(int numero) {
        this.numero = numero;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) {
        this.status = status;
    }
}
