package org.example;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ImovelDAO extends BaseDAO {

    /**
     * Cadastra um novo imóvel
     */
    public boolean cadastrar(Imovel imovel) {
        String sql = """
            INSERT INTO IMOVEL (endereco, tipo, quartos, banheiros, area, valor_aluguel, descricao, status)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pre.setString(1, imovel.getEndereco());
            pre.setString(2, imovel.getTipo());
            pre.setInt(3, imovel.getQuartos());
            pre.setInt(4, imovel.getBanheiros());
            pre.setBigDecimal(5, imovel.getArea());
            pre.setBigDecimal(6, imovel.getValorAluguel());
            pre.setString(7, imovel.getDescricao());
            pre.setString(8, imovel.getStatus());

            int linhasAfetadas = pre.executeUpdate();

            if (linhasAfetadas > 0) {
                try (ResultSet rs = pre.getGeneratedKeys()) {
                    if (rs.next()) {
                        imovel.setId(rs.getLong(1));
                    }
                }
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar imóvel: " + e.getMessage());
        }

        return false;
    }

    /**
     * Lista todos os imóveis
     */
    public List<Imovel> obterTodos() {
        List<Imovel> imoveis = new ArrayList<>();

        String sql = "SELECT * FROM IMOVEL ORDER BY endereco";

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql);
             ResultSet rs = pre.executeQuery()) {

            while (rs.next()) {
                Imovel imovel = criarImovelFromResultSet(rs);
                imoveis.add(imovel);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar imóveis: " + e.getMessage());
        }

        return imoveis;
    }

    /**
     * Lista imóveis disponíveis para aluguel
     */
    public List<Imovel> obterDisponiveis() {
        List<Imovel> imoveis = new ArrayList<>();

        String sql = "SELECT * FROM IMOVEL WHERE status = 'DISPONIVEL' ORDER BY valor_aluguel";

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql);
             ResultSet rs = pre.executeQuery()) {

            while (rs.next()) {
                Imovel imovel = criarImovelFromResultSet(rs);
                imoveis.add(imovel);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar imóveis disponíveis: " + e.getMessage());
        }

        return imoveis;
    }

    /**
     * Busca imóvel por ID
     */
    public Imovel obterPorId(Long id) {
        String sql = "SELECT * FROM IMOVEL WHERE id_imovel = ?";

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql)) {

            pre.setLong(1, id);

            try (ResultSet rs = pre.executeQuery()) {
                if (rs.next()) {
                    return criarImovelFromResultSet(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar imóvel por ID: " + e.getMessage());
        }

        return null;
    }

    /**
     * Atualiza o status de um imóvel
     */
    public boolean atualizarStatus(Long id, String novoStatus) {
        String sql = "UPDATE IMOVEL SET status = ? WHERE id_imovel = ?";

        try (Connection con = con();
             PreparedStatement pre = con.prepareStatement(sql)) {

            pre.setString(1, novoStatus);
            pre.setLong(2, id);

            return pre.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar status do imóvel: " + e.getMessage());
        }

        return false;
    }

    /**
     * Método auxiliar para criar objeto Imovel a partir do ResultSet
     */
    private Imovel criarImovelFromResultSet(ResultSet rs) throws SQLException {
        return new Imovel(
                rs.getLong("id_imovel"),
                rs.getString("endereco"),
                rs.getString("tipo"),
                rs.getInt("quartos"),
                rs.getInt("banheiros"),
                rs.getBigDecimal("area"),
                rs.getBigDecimal("valor_aluguel"),
                rs.getString("descricao"),
                rs.getString("status")
        );
    }
}