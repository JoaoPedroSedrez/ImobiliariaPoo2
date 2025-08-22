package org.example;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ContratoExpirando {
    private Long idContrato;
    private LocalDate dataFim;
    private BigDecimal valorAluguel;
    private String nomeCliente;
    private String telefoneCliente;
    private String enderecoImovel;
    private int diasParaVencimento;

    // Construtor padrão
    public ContratoExpirando() {}

    // Construtor com parâmetros
    public ContratoExpirando(Long idContrato, LocalDate dataFim, BigDecimal valorAluguel,
                             String nomeCliente, String telefoneCliente, String enderecoImovel,
                             int diasParaVencimento) {
        this.idContrato = idContrato;
        this.dataFim = dataFim;
        this.valorAluguel = valorAluguel;
        this.nomeCliente = nomeCliente;
        this.telefoneCliente = telefoneCliente;
        this.enderecoImovel = enderecoImovel;
        this.diasParaVencimento = diasParaVencimento;
    }

    // Getters e Setters
    public Long getIdContrato() {
        return idContrato;
    }

    public void setIdContrato(Long idContrato) {
        this.idContrato = idContrato;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public BigDecimal getValorAluguel() {
        return valorAluguel;
    }

    public void setValorAluguel(BigDecimal valorAluguel) {
        this.valorAluguel = valorAluguel;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getTelefoneCliente() {
        return telefoneCliente;
    }

    public void setTelefoneCliente(String telefoneCliente) {
        this.telefoneCliente = telefoneCliente;
    }

    public String getEnderecoImovel() {
        return enderecoImovel;
    }

    public void setEnderecoImovel(String enderecoImovel) {
        this.enderecoImovel = enderecoImovel;
    }

    public int getDiasParaVencimento() {
        return diasParaVencimento;
    }

    public void setDiasParaVencimento(int diasParaVencimento) {
        this.diasParaVencimento = diasParaVencimento;
    }

    @Override
    public String toString() {
        return "ContratoExpirando{" +
                "idContrato=" + idContrato +
                ", dataFim=" + dataFim +
                ", valorAluguel=" + valorAluguel +
                ", nomeCliente='" + nomeCliente + '\'' +
                ", telefoneCliente='" + telefoneCliente + '\'' +
                ", enderecoImovel='" + enderecoImovel + '\'' +
                ", diasParaVencimento=" + diasParaVencimento +
                '}';
    }
}