
package br.com.consorciomotos.dao;

import br.com.consorciomotos.config.Conexao;
import br.com.consorciomotos.model.Moto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MotoDAO {

    public void salvar(Moto moto) throws SQLException {

        String sql = """
            INSERT INTO motos
            (marca, modelo, ano, cor, valor, quantidade, ativo)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, moto.getMarca());
            stmt.setString(2, moto.getModelo());
            stmt.setInt(3, moto.getAno());
            stmt.setString(4, moto.getCor());
            stmt.setDouble(5, moto.getValor());
            stmt.setInt(6, moto.getQuantidade());
            stmt.setBoolean(7, moto.isAtivo());

            stmt.executeUpdate();
        }
    }

    public List<Moto> listar() throws SQLException {

        List<Moto> motos = new ArrayList<>();

       String sql = """
    SELECT * FROM motos
    WHERE ativo = TRUE AND quantidade > 0
    ORDER BY marca, modelo
""";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Moto moto = new Moto(
                    rs.getString("marca"),
                    rs.getString("modelo"),
                    rs.getInt("ano"),
                    rs.getString("cor"),
                    rs.getDouble("valor"),
                    rs.getInt("quantidade"),
                    rs.getBoolean("ativo")
                );

                moto.setId(rs.getLong("id"));

                motos.add(moto);
            }
        }

        return motos;
    }

    public void atualizar(Moto moto) throws SQLException {

        String sql = """
            UPDATE motos SET
            marca = ?,
            modelo = ?,
            ano = ?,
            cor = ?,
            valor = ?,
            quantidade = ?,
            ativo = ?
            WHERE id = ?
            """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, moto.getMarca());
            stmt.setString(2, moto.getModelo());
            stmt.setInt(3, moto.getAno());
            stmt.setString(4, moto.getCor());
            stmt.setDouble(5, moto.getValor());
            stmt.setInt(6, moto.getQuantidade());
            stmt.setBoolean(7, moto.isAtivo());
            stmt.setLong(8, moto.getId());

            stmt.executeUpdate();
        }
    }

    public void desativar(Long id) throws SQLException {

        String sql = "UPDATE motos SET ativo = 0 WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }
}
