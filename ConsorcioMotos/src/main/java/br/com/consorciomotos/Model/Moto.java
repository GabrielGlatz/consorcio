
package br.com.consorciomotos.model;

public class Moto {

    private Long id;
    private String marca;
    private String modelo;
    private int ano;
    private String cor;
    private double valor;
    private int quantidade;
    private boolean ativo;

    public Moto() {
    }

    public Moto(String marca, String modelo, int ano,
                String cor, double valor, int quantidade,
                boolean ativo) {

        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
        this.valor = valor;
        this.quantidade = quantidade;
        this.ativo = ativo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }

    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
