package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe responsável por gerenciar a conexão com o banco de dados.
 * Utiliza o padrão Singleton para garantir uma única conexão ativa.
 */
public class Conexao {

    private static Connection connection = null;

    // Método que retorna a conexão com o banco de dados
    public static Connection getConnection() {

        try {
            // Verifica se a conexão está nula ou foi encerrada
            if (connection == null || connection.isClosed()) {

                String user = "postgres";
                String password = "123456";

                // Carrega o driver do PostgreSQL
                Class.forName("org.postgresql.Driver");

                // Cria a conexão com o banco da clínica veterinária
                connection = DriverManager.getConnection(
                        "jdbc:postgresql://localhost:5432/bdclinicaveterinaria", user, password);
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Retorna a conexão criada
        return connection;
    }
}