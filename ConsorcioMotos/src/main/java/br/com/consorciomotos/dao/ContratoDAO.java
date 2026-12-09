
package br.com.consorciomotos.dao;

import br.com.consorciomotos.config.Conexao;
import br.com.consorciomotos.model.Contrato;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContratoDAO {

    // CADASTRAR CONTRATO
    public boolean cadastrar(Contrato contrato) {

        String sql = """
            INSERT INTO contratos (
                cliente_id,
                moto_id,
                data_contrato,
                valor_moto,
                quantidade_parcelas,
                valor_parcela,
                valor_total,
                dia_vencimento,
                status,
                observacao
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, contrato.getClienteId());
            stmt.setLong(2, contrato.getMotoId());
            stmt.setDate(3, Date.valueOf(contrato.getDataContrato()));
            stmt.setBigDecimal(4, contrato.getValorMoto());
            stmt.setInt(5, contrato.getQuantidadeParcelas());
            stmt.setBigDecimal(6, contrato.getValorParcela());
            stmt.setBigDecimal(7, contrato.getValorTotal());
            stmt.setInt(8, contrato.getDiaVencimento());
            stmt.setString(9, contrato.getStatus());
            stmt.setString(10, contrato.getObservacao());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar contrato:");
            e.printStackTrace();
            return false;
        }
    }

    // LISTAR TODOS OS CONTRATOS
    public List<Contrato> listarTodos() {

        List<Contrato> contratos = new ArrayList<>();

        String sql = """
            SELECT *
            FROM contratos
            ORDER BY id DESC
        """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Contrato contrato = new Contrato(
                    rs.getLong("cliente_id"),
                    rs.getLong("moto_id"),
                    rs.getDate("data_contrato").toLocalDate(),
                    rs.getBigDecimal("valor_moto"),
                    rs.getInt("quantidade_parcelas"),
                    rs.getBigDecimal("valor_parcela"),
                    rs.getBigDecimal("valor_total"),
                    rs.getInt("dia_vencimento"),
                    rs.getString("status"),
                    rs.getString("observacao")
                );

                contrato.setId(rs.getLong("id"));

                contratos.add(contrato);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar contratos:");
            e.printStackTrace();
        }

        return contratos;
    }

    // BUSCAR CONTRATOS DE UMA MOTO
    public List<Contrato> listarPorMoto(Long motoId) {

        List<Contrato> contratos = new ArrayList<>();

        String sql = """
            SELECT *
            FROM contratos
            WHERE moto_id = ?
            ORDER BY id DESC
        """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, motoId);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Contrato contrato = new Contrato(
                        rs.getLong("cliente_id"),
                        rs.getLong("moto_id"),
                        rs.getDate("data_contrato").toLocalDate(),
                        rs.getBigDecimal("valor_moto"),
                        rs.getInt("quantidade_parcelas"),
                        rs.getBigDecimal("valor_parcela"),
                        rs.getBigDecimal("valor_total"),
                        rs.getInt("dia_vencimento"),
                        rs.getString("status"),
                        rs.getString("observacao")
                    );

                    contrato.setId(rs.getLong("id"));

                    contratos.add(contrato);
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar contratos da moto:");
            e.printStackTrace();
        }

        return contratos;
    }
}
