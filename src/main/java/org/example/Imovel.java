package org.example;

import java.math.BigDecimal;

public class Imovel {
    private Long id;
    private String endereco;
    private String tipo; // Casa, Apartamento, Sala Comercial, etc.
    private Integer quartos;
    private Integer banheiros;
    private BigDecimal area;
    private BigDecimal valorAluguel;
    private String descricao;
    private String status; // DISPONIVEL, ALUGADO, MANUTENCAO

    // Construtor padrão
    public Imovel() {}

    // Construtor com parâmetros
    public Imovel(Long id, String endereco, String tipo, Integer quartos,
                  Integer banheiros, BigDecimal area, BigDecimal valorAluguel,
                  String descricao, String status) {
        this.id = id;
        this.endereco = endereco;
        this.tipo = tipo;
        this.quartos = quartos;
        this.banheiros = banheiros;
        this.area = area;
        this.valorAluguel = valorAluguel;
        this.descricao = descricao;
        this.status = status;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getQuartos() {
        return quartos;
    }

    public void setQuartos(Integer quartos) {
        this.quartos = quartos;
    }

    public Integer getBanheiros() {
        return banheiros;
    }

    public void setBanheiros(Integer banheiros) {
        this.banheiros = banheiros;
    }

    public BigDecimal getArea() {
        return area;
    }

    public void setArea(BigDecimal area) {
        this.area = area;
    }

    public BigDecimal getValorAluguel() {
        return valorAluguel;
    }

    public void setValorAluguel(BigDecimal valorAluguel) {
        this.valorAluguel = valorAluguel;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Imovel{" +
                "id=" + id +
                ", endereco='" + endereco + '\'' +
                ", tipo='" + tipo + '\'' +
                ", quartos=" + quartos +
                ", banheiros=" + banheiros +
                ", area=" + area +
                ", valorAluguel=" + valorAluguel +
                ", descricao='" + descricao + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}