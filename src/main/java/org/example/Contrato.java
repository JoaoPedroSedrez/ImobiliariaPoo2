package org.example;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Contrato {
    private Long id;
    private Long idCliente;
    private Long idImovel;
    private BigDecimal valorAluguel;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private Integer diaVencimento;
    private String observacoes;
    private String status; // ATIVO, FINALIZADO, RESCINDIDO

    // Construtor padrão
    public Contrato() {}

    // Construtor com parâmetros
    public Contrato(Long id, Long idCliente, Long idImovel, BigDecimal valorAluguel,
                    LocalDate dataInicio, LocalDate dataFim, Integer diaVencimento,
                    String observacoes, String status) {
        this.id = id;
        this.idCliente = idCliente;
        this.idImovel = idImovel;
        this.valorAluguel = valorAluguel;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.diaVencimento = diaVencimento;
        this.observacoes = observacoes;
        this.status = status;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public Long getIdImovel() {
        return idImovel;
    }

    public void setIdImovel(Long idImovel) {
        this.idImovel = idImovel;
    }

    public BigDecimal getValorAluguel() {
        return valorAluguel;
    }

    public void setValorAluguel(BigDecimal valorAluguel) {
        this.valorAluguel = valorAluguel;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public Integer getDiaVencimento() {
        return diaVencimento;
    }

    public void setDiaVencimento(Integer diaVencimento) {
        this.diaVencimento = diaVencimento;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Contrato{" +
                "id=" + id +
                ", idCliente=" + idCliente +
                ", idImovel=" + idImovel +
                ", valorAluguel=" + valorAluguel +
                ", dataInicio=" + dataInicio +
                ", dataFim=" + dataFim +
                ", diaVencimento=" + diaVencimento +
                ", observacoes='" + observacoes + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}