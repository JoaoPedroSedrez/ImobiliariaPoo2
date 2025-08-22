package org.example;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ContratoDAO extends BaseDAO {

    /**
     * Cadastra um novo contrato
     */
    public boolean cadastrar(Contrato contrato) {
        String sql = """
            INSERT INTO CONTRATO (id_cliente, id_imovel, valor_aluguel, data_inicio, data_fim, 
                                 dia_vencimento, observacoes, status)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pre.setLong(1, contrato.getIdCliente());
            pre.setLong(2, contrato.getIdImovel());
            pre.setBigDecimal(3, contrato.getValorAluguel());
            pre.setDate(4, Date.valueOf(contrato.getDataInicio()));
            pre.setDate(5, Date.valueOf(contrato.getDataFim()));
            pre.setInt(6, contrato.getDiaVencimento());
            pre.setString(7, contrato.getObservacoes());
            pre.setString(8, contrato.getStatus());

            int linhasAfetadas = pre.executeUpdate();

            if (linhasAfetadas > 0) {
                try (ResultSet rs = pre.getGeneratedKeys()) {
                    if (rs.next()) {
                        contrato.setId(rs.getLong(1));
                    }
                }
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar contrato: " + e.getMessage());
        }

        return false;
    }

    /**
     * Lista todos os contratos
     */
    public List<Contrato> obterTodos() {
        List<Contrato> contratos = new ArrayList<>();

        String sql = "SELECT * FROM CONTRATO ORDER BY data_inicio DESC";

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql);
             ResultSet rs = pre.executeQuery()) {

            while (rs.next()) {
                Contrato contrato = criarContratoFromResultSet(rs);
                contratos.add(contrato);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar contratos: " + e.getMessage());
        }

        return contratos;
    }

    /**
     * Lista contratos ativos
     */
    public List<Contrato> obterAtivos() {
        List<Contrato> contratos = new ArrayList<>();

        String sql = "SELECT * FROM CONTRATO WHERE status = 'ATIVO' ORDER BY data_inicio DESC";

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql);
             ResultSet rs = pre.executeQuery()) {

            while (rs.next()) {
                Contrato contrato = criarContratoFromResultSet(rs);
                contratos.add(contrato);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar contratos ativos: " + e.getMessage());
        }

        return contratos;
    }

    /**
     * Lista contratos expirando em 30 dias
     */
    public List<ContratoExpirando> obterContratosExpirandoEm30Dias() {
        List<ContratoExpirando> contratos = new ArrayList<>();

        String sql = """
            SELECT 
                c.id_contrato,
                c.data_fim,
                c.valor_aluguel,
                c.status,
                cl.nome as nome_cliente,
                cl.telefone as telefone_cliente,
                i.endereco as endereco_imovel,
                DATEDIFF(c.data_fim, CURDATE()) as dias_para_vencimento
            FROM CONTRATO c
            INNER JOIN CLIENTE cl ON c.id_cliente = cl.id_cliente
            INNER JOIN IMOVEL i ON c.id_imovel = i.id_imovel
            WHERE c.status = 'ATIVO' 
              AND DATEDIFF(c.data_fim, CURDATE()) <= 30
              AND DATEDIFF(c.data_fim, CURDATE()) >= 0
            ORDER BY dias_para_vencimento ASC
            """;

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql);
             ResultSet rs = pre.executeQuery()) {

            while (rs.next()) {
                ContratoExpirando contrato = new ContratoExpirando(
                        rs.getLong("id_contrato"),
                        rs.getDate("data_fim").toLocalDate(),
                        rs.getBigDecimal("valor_aluguel"),
                        rs.getString("nome_cliente"),
                        rs.getString("telefone_cliente"),
                        rs.getString("endereco_imovel"),
                        rs.getInt("dias_para_vencimento")
                );
                contratos.add(contrato);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar contratos expirando: " + e.getMessage());
        }

        return contratos;
    }

    /**
     * Busca contrato por ID
     */
    public Contrato obterPorId(Long id) {
        String sql = "SELECT * FROM CONTRATO WHERE id_contrato = ?";

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql)) {

            pre.setLong(1, id);

            try (ResultSet rs = pre.executeQuery()) {
                if (rs.next()) {
                    return criarContratoFromResultSet(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar contrato por ID: " + e.getMessage());
        }

        return null;
    }

    /**
     * Finaliza um contrato
     */
    public boolean finalizarContrato(Long id) {
        String sql = "UPDATE CONTRATO SET status = 'FINALIZADO' WHERE id_contrato = ?";

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql)) {

            pre.setLong(1, id);
            return pre.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao finalizar contrato: " + e.getMessage());
        }

        return false;
    }

    /**
     * Método auxiliar para criar objeto Contrato a partir do ResultSet
     */
    private Contrato criarContratoFromResultSet(ResultSet rs) throws SQLException {
        return new Contrato(
                rs.getLong("id_contrato"),
                rs.getLong("id_cliente"),
                rs.getLong("id_imovel"),
                rs.getBigDecimal("valor_aluguel"),
                rs.getDate("data_inicio").toLocalDate(),
                rs.getDate("data_fim").toLocalDate(),
                rs.getInt("dia_vencimento"),
                rs.getString("observacoes"),
                rs.getString("status")
        );
    }
}