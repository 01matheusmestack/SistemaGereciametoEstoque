package com.estoque.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Responsável por abrir a conexão com o banco SQLite
 * e garantir que a tabela "produtos" exista.
 *
 * O SQLite não precisa de servidor: ele salva tudo em um único
 * arquivo (estoque.db) que será criado na pasta do projeto.
 */
public class ConexaoBD {

    private static final String URL = "jdbc:sqlite:estoque.db";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    /**
     * Cria a tabela de produtos caso ela ainda não exista.
     * Deve ser chamado uma vez, no início do programa.
     */
    public static void iniciarBanco() {
        String sql = """
                CREATE TABLE IF NOT EXISTS produtos (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nome TEXT NOT NULL,
                    categoria TEXT,
                    quantidade INTEGER NOT NULL DEFAULT 0,
                    preco_unitario REAL NOT NULL DEFAULT 0
                );
                """;

        try (Connection conexao = conectar();
             Statement stmt = conexao.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Erro ao iniciar o banco de dados: " + e.getMessage());
        }
    }
}
