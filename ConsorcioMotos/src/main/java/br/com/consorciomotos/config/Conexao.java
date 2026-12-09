
package br.com.consorciomotos.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL =
        "jdbc:mysql://localhost:3306/consorcio_motos?useSSL=false&serverTimezone=America/Sao_Paulo";

    private static final String USUARIO = "root";

    private static final String SENHA = "gabriel123";

    // Método para conectar ao banco de dados
    public static Connection conectar() throws SQLException {

        return DriverManager.getConnection(
            URL,
            USUARIO,
            SENHA
        );
    }

    // Método para testar a conexão
    public static void testarConexao() {

        try (Connection conexao = conectar()) {

            System.out.println("MySQL conectado com sucesso!");

        } catch (SQLException e) {

            System.out.println("Erro na conexão com MySQL:");

            e.printStackTrace();
        }
    }
}
