package com.estoque;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexaoDB {

    // Método que conecta e retorna a conexão ativa
    public static Connection conectar() {
        Connection conexao = null;
        try {
            // Essa string mágica cria o arquivo se ele não existir
            String url = "jdbc:sqlite:estoque.db";
            conexao = DriverManager.getConnection(url);
            System.out.println("Conexão com SQLite estabelecida!");
        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
        }
        return conexao;
    }

    // Método para criar a tabela de produtos (se não existir)
    public static void criarTabela() {
        // SQL puro: Cria tabela 'produtos' com ID, NOME, PRECO e QUANTIDADE
        String sql = "CREATE TABLE IF NOT EXISTS produtos ("
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + " nome TEXT NOT NULL,"
                + " preco REAL,"
                + " quantidade INTEGER"
                + ");";

        try (Connection conn = conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tabela 'produtos' verificada/criada com sucesso.");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }
    
    // Um main só para testar se funcionou agora
    public static void main(String[] args) {
        criarTabela();
    }
}