package br.com.dao;

import br.com.model.Categoria;
import br.com.model.Produto;
import br.com.util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO responsável pela persistência da entidade Produto.
 *
 * Padrão DAO: isola toda a lógica de acesso ao banco desta classe,
 * mantendo o Servlet apenas com responsabilidade de controle de fluxo.
 *
 * @author SENAI TDES 2024/1 M1
 */
public class ProdutoDAO {

    // ----------------------------------------------------------------
    // LISTAR TODOS
    // ----------------------------------------------------------------

    /**
     * Retorna todos os produtos com o nome da categoria (JOIN).
     *
     * @return lista de Produto com Categoria preenchida
     */
    public List<Produto> listar() {
        List<Produto> produtos = new ArrayList<>();

        // JOIN traz o nome da categoria para exibir na consulta
        String sql = "SELECT p.id_produto, p.nome_produto, p.preco, p.estoque, "
                   + "       p.id_categoria, c.nome_categoria "
                   + "FROM produtos p "
                   + "INNER JOIN CATEGORIAS c ON p.id_categoria = c.id_categoria "
                   + "ORDER BY p.id_produto";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                // Monta objeto Categoria (apenas id e nome, suficiente para a listagem)
                Categoria cat = new Categoria();
                cat.setIdCategoria(rs.getInt("id_categoria"));
                cat.setNomeCategoria(rs.getString("nome_categoria"));

                // Monta objeto Produto
                Produto produto = new Produto();
                produto.setId_Produto(rs.getInt("id_produto"));
                produto.setNome_Produto(rs.getString("nome_produto"));
                produto.setPreco(rs.getDouble("preco"));
                produto.setEstoque(rs.getDouble("estoque"));
                produto.setId_Categoria(rs.getInt("id_categoria"));
                produto.setCategoria(cat); // referência ao objeto Categoria

                produtos.add(produto);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar produtos.", e);
        }

        return produtos;
    }

    // ----------------------------------------------------------------
    // BUSCAR POR ID
    // ----------------------------------------------------------------

    /**
     * Busca um produto pelo seu ID (usado para preencher o formulário de edição).
     *
     * @param id identificador do produto
     * @return Produto encontrado ou null
     */
    public Produto buscarPorId(int id) {
        String sql = "SELECT p.id_produto, p.nome_produto, p.preco, p.estoque, "
                   + "       p.id_categoria, c.nome_categoria "
                   + "FROM produtos p "
                   + "INNER JOIN CATEGORIAS c ON p.id_categoria = c.id_categoria "
                   + "WHERE p.id_produto = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Categoria cat = new Categoria();
                    cat.setIdCategoria(rs.getInt("id_categoria"));
                    cat.setNomeCategoria(rs.getString("nome_categoria"));

                    Produto produto = new Produto();
                    produto.setId_Produto(rs.getInt("id_produto"));
                    produto.setNome_Produto(rs.getString("nome_produto"));
                    produto.setPreco(rs.getDouble("preco"));
                    produto.setEstoque(rs.getDouble("estoque"));
                    produto.setId_Categoria(rs.getInt("id_categoria"));
                    produto.setCategoria(cat);

                    return produto;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar produto por ID.", e);
        }

        return null;
    }

    // ----------------------------------------------------------------
    // INSERIR
    // ----------------------------------------------------------------

    /**
     * Insere um novo produto no banco de dados.
     *
     * @param produto objeto com os dados a gravar
     */
    public void inserir(Produto produto) {
        String sql = "INSERT INTO produtos (nome_produto, preco, estoque, id_categoria) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, produto.getNome_Produto());
            stmt.setDouble(2, produto.getPreco());
            stmt.setDouble(3, produto.getEstoque());
            stmt.setInt(4, produto.getId_Categoria());
            stmt.executeUpdate(); // executa o INSERT

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir produto.", e);
        }
    }

    // ----------------------------------------------------------------
    // ATUALIZAR
    // ----------------------------------------------------------------

    /**
     * Atualiza os dados de um produto existente.
     *
     * @param produto objeto com id e dados atualizados
     */
    public void atualizar(Produto produto) {
        String sql = "UPDATE produtos "
                   + "SET nome_produto = ?, preco = ?, estoque = ?, id_categoria = ? "
                   + "WHERE id_produto = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, produto.getNome_Produto());
            stmt.setDouble(2, produto.getPreco());
            stmt.setDouble(3, produto.getEstoque());
            stmt.setInt(4, produto.getId_Categoria());
            stmt.setInt(5, produto.getId_Produto()); // condição WHERE

            stmt.executeUpdate(); // executa o UPDATE

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar produto.", e);
        }
    }

    // ----------------------------------------------------------------
    // EXCLUIR
    // ----------------------------------------------------------------

    /**
     * Remove um produto pelo ID.
     *
     * @param id identificador do produto a remover
     */
    public void excluir(int id) {
        String sql = "DELETE FROM produtos WHERE id_produto = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate(); // executa o DELETE

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir produto.", e);
        }
    }
}