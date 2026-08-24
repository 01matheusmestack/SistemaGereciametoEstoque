package com.estoque.dao;

import com.estoque.model.Produto;
import com.estoque.util.ConexaoBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO = "Data Access Object".
 * É a única classe que conversa diretamente com o banco de dados.
 * Todo o SQL do sistema fica concentrado aqui.
 */
public class ProdutoDAO {

    // ---------- CREATE ----------
    public void inserir(Produto produto) {
        String sql = "INSERT INTO produtos (nome, categoria, quantidade, preco_unitario) VALUES (?, ?, ?, ?)";

        try (Connection conexao = ConexaoBD.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getCategoria());
            stmt.setInt(3, produto.getQuantidade());
            stmt.setDouble(4, produto.getPrecoUnitario());

            stmt.executeUpdate();
            System.out.println("Produto cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao inserir produto: " + e.getMessage());
        }
    }

    // ---------- READ (todos) ----------
    public List<Produto> listarTodos() {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produtos ORDER BY nome";

        try (Connection conexao = ConexaoBD.conectar();
             Statement stmt = conexao.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                produtos.add(mapearProduto(rs));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar produtos: " + e.getMessage());
        }

        return produtos;
    }

    // ---------- READ (por id) ----------
    public Produto buscarPorId(int id) {
        String sql = "SELECT * FROM produtos WHERE id = ?";

        try (Connection conexao = ConexaoBD.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapearProduto(rs);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar produto: " + e.getMessage());
        }

        return null; // não encontrou
    }

    // ---------- READ (busca por nome, usada para pesquisa) ----------
    public List<Produto> buscarPorNome(String termo) {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produtos WHERE nome LIKE ? ORDER BY nome";

        try (Connection conexao = ConexaoBD.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, "%" + termo + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                produtos.add(mapearProduto(rs));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar produto: " + e.getMessage());
        }

        return produtos;
    }

    // ---------- UPDATE ----------
    public void atualizar(Produto produto) {
        String sql = "UPDATE produtos SET nome = ?, categoria = ?, quantidade = ?, preco_unitario = ? WHERE id = ?";

        try (Connection conexao = ConexaoBD.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getCategoria());
            stmt.setInt(3, produto.getQuantidade());
            stmt.setDouble(4, produto.getPrecoUnitario());
            stmt.setInt(5, produto.getId());

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("Produto atualizado com sucesso!");
            } else {
                System.out.println("Nenhum produto encontrado com esse ID.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar produto: " + e.getMessage());
        }
    }

    /**
     * Atualiza apenas a quantidade (usado para entrada/saída rápida de estoque).
     * delta pode ser positivo (entrada) ou negativo (saída).
     */
    public boolean ajustarQuantidade(int id, int delta) {
        String sql = "UPDATE produtos SET quantidade = quantidade + ? WHERE id = ? AND quantidade + ? >= 0";

        try (Connection conexao = ConexaoBD.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, delta);
            stmt.setInt(2, id);
            stmt.setInt(3, delta);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao ajustar quantidade: " + e.getMessage());
            return false;
        }
    }

    // ---------- DELETE ----------
    public boolean deletar(int id) {
        String sql = "DELETE FROM produtos WHERE id = ?";

        try (Connection conexao = ConexaoBD.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao deletar produto: " + e.getMessage());
            return false;
        }
    }

    // ---------- Extra: produtos com estoque baixo ----------
    public List<Produto> listarComEstoqueBaixo(int limite) {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produtos WHERE quantidade <= ? ORDER BY quantidade";

        try (Connection conexao = ConexaoBD.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, limite);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                produtos.add(mapearProduto(rs));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar estoque baixo: " + e.getMessage());
        }

        return produtos;
    }

    // Converte uma linha do ResultSet em um objeto Produto
    private Produto mapearProduto(ResultSet rs) throws SQLException {
        return new Produto(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("categoria"),
                rs.getInt("quantidade"),
                rs.getDouble("preco_unitario")
        );
    }
}
