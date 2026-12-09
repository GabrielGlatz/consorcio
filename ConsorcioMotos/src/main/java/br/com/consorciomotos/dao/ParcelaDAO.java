
package br.com.consorciomotos.dao;

import br.com.consorciomotos.config.Conexao;
import br.com.consorciomotos.model.Parcela;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class ParcelaDAO {

    // CADASTRAR UMA PARCELA
    public boolean cadastrar(Parcela parcela) {

        String sql = """
            INSERT INTO parcelas
            (contrato_id, numero, data_vencimento, valor, status)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, parcela.getContratoId());
            stmt.setInt(2, parcela.getNumero());
            stmt.setDate(3, Date.valueOf(parcela.getDataVencimento()));
            stmt.setBigDecimal(4, parcela.getValor());
            stmt.setString(5, parcela.getStatus());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar parcela:");
            e.printStackTrace();
            return false;
        }
    }

    // LISTAR TODAS AS PARCELAS
    public List<Parcela> listarTodas() {

        List<Parcela> parcelas = new ArrayList<>();

        String sql = """
            SELECT * FROM parcelas
            ORDER BY data_vencimento ASC
        """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Parcela parcela = new Parcela(
                    rs.getLong("contrato_id"),
                    rs.getInt("numero"),
                    rs.getDate("data_vencimento").toLocalDate(),
                    rs.getBigDecimal("valor"),
                    rs.getString("status")
                );

                parcela.setId(rs.getLong("id"));

                parcelas.add(parcela);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar parcelas:");
            e.printStackTrace();
        }

        return parcelas;
    }

    // LISTAR PARCELAS DE UM CONTRATO
    public List<Parcela> listarPorContrato(Long contratoId) {

        List<Parcela> parcelas = new ArrayList<>();

        String sql = """
            SELECT * FROM parcelas
            WHERE contrato_id = ?
            ORDER BY numero ASC
        """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, contratoId);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Parcela parcela = new Parcela(
                        rs.getLong("contrato_id"),
                        rs.getInt("numero"),
                        rs.getDate("data_vencimento").toLocalDate(),
                        rs.getBigDecimal("valor"),
                        rs.getString("status")
                    );

                    parcela.setId(rs.getLong("id"));

                    parcelas.add(parcela);
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar parcelas:");
            e.printStackTrace();
        }

        return parcelas;
    }

    // ATUALIZAR STATUS DA PARCELA
    public boolean atualizarStatus(Long id, String status) {

        String sql = """
            UPDATE parcelas
            SET status = ?
            WHERE id = ?
        """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setLong(2, id);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar parcela:");
            e.printStackTrace();
            return false;
        }
    }

    // IDENTIFICAR PARCELAS ATRASADAS
    public int atualizarAtrasadas() {

        String sql = """
            UPDATE parcelas
            SET status = 'ATRASADA'
            WHERE data_vencimento < CURDATE()
            AND status = 'PENDENTE'
        """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            return stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar atrasos:");
            e.printStackTrace();
            return 0;
        }
    }
}
