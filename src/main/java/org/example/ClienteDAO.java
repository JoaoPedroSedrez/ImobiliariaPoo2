package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO extends BaseDAO {

    /**
     * Cadastra um novo cliente
     */
    public boolean cadastrar(Cliente cliente) {
        String sql = """
            INSERT INTO CLIENTE (nome, cpf, email, telefone, endereco, profissao, estado_civil)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pre.setString(1, cliente.getNome());
            pre.setString(2, cliente.getCpf());
            pre.setString(3, cliente.getEmail());
            pre.setString(4, cliente.getTelefone());
            pre.setString(5, cliente.getEndereco());
            pre.setString(6, cliente.getProfissao());
            pre.setString(7, cliente.getEstadoCivil());

            int linhasAfetadas = pre.executeUpdate();

            if (linhasAfetadas > 0) {
                try (ResultSet rs = pre.getGeneratedKeys()) {
                    if (rs.next()) {
                        cliente.setId(rs.getLong(1));
                    }
                }
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar cliente: " + e.getMessage());
        }

        return false;
    }

    /**
     * Lista todos os clientes
     */
    public List<Cliente> obterTodos() {
        List<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT * FROM CLIENTE ORDER BY nome";

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql);
             ResultSet rs = pre.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = criarClienteFromResultSet(rs);
                clientes.add(cliente);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar clientes: " + e.getMessage());
        }

        return clientes;
    }

    /**
     * Busca cliente por ID
     */
    public Cliente obterPorId(Long id) {
        String sql = "SELECT * FROM CLIENTE WHERE id_cliente = ?";

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql)) {

            pre.setLong(1, id);

            try (ResultSet rs = pre.executeQuery()) {
                if (rs.next()) {
                    return criarClienteFromResultSet(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar cliente por ID: " + e.getMessage());
        }

        return null;
    }

    /**
     * Busca cliente por CPF
     */
    public Cliente obterPorCpf(String cpf) {
        String sql = "SELECT * FROM CLIENTE WHERE cpf = ?";

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql)) {

            pre.setString(1, cpf);

            try (ResultSet rs = pre.executeQuery()) {
                if (rs.next()) {
                    return criarClienteFromResultSet(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar cliente por CPF: " + e.getMessage());
        }

        return null;
    }

    /**
     * Obtém clientes com mais contratos (relatório)
     */
    public List<ClienteComContratos> obterClientesComMaisContratos() {
        List<ClienteComContratos> resultado = new ArrayList<>();

        String sql = """
            SELECT 
                c.id_cliente,
                c.nome,
                c.email,
                c.telefone,
                COUNT(ct.id_contrato) as total_contratos
            FROM CLIENTE c
            INNER JOIN CONTRATO ct ON c.id_cliente = ct.id_cliente
            GROUP BY c.id_cliente, c.nome, c.email, c.telefone
            ORDER BY total_contratos DESC, c.nome
            """;

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql);
             ResultSet rs = pre.executeQuery()) {

            while (rs.next()) {
                ClienteComContratos cliente = new ClienteComContratos(
                        rs.getLong("id_cliente"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("telefone"),
                        rs.getLong("total_contratos")
                );
                resultado.add(cliente);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar clientes com mais contratos: " + e.getMessage());
        }

        return resultado;
    }

    /**
     * Método auxiliar para criar objeto Cliente a partir do ResultSet
     */
    private Cliente criarClienteFromResultSet(ResultSet rs) throws SQLException {
        return new Cliente(
                rs.getLong("id_cliente"),
                rs.getString("nome"),
                rs.getString("cpf"),
                rs.getString("email"),
                rs.getString("telefone"),
                rs.getString("endereco"),
                rs.getString("profissao"),
                rs.getString("estado_civil")
        );
    }
}