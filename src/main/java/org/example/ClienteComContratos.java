package org.example;

public class ClienteComContratos {
    private Long idCliente;
    private String nomeCliente;
    private String emailCliente;
    private String telefoneCliente;
    private long totalContratos;

    // Construtor padrão
    public ClienteComContratos() {}

    // Construtor com parâmetros
    public ClienteComContratos(Long idCliente, String nomeCliente, String emailCliente,
                               String telefoneCliente, long totalContratos) {
        this.idCliente = idCliente;
        this.nomeCliente = nomeCliente;
        this.emailCliente = emailCliente;
        this.telefoneCliente = telefoneCliente;
        this.totalContratos = totalContratos;
    }

    // Getters e Setters
    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    public String getTelefoneCliente() {
        return telefoneCliente;
    }

    public void setTelefoneCliente(String telefoneCliente) {
        this.telefoneCliente = telefoneCliente;
    }

    public long getTotalContratos() {
        return totalContratos;
    }

    public void setTotalContratos(long totalContratos) {
        this.totalContratos = totalContratos;
    }

    @Override
    public String toString() {
        return "ClienteComContratos{" +
                "idCliente=" + idCliente +
                ", nomeCliente='" + nomeCliente + '\'' +
                ", emailCliente='" + emailCliente + '\'' +
                ", telefoneCliente='" + telefoneCliente + '\'' +
                ", totalContratos=" + totalContratos +
                '}';
    }
}