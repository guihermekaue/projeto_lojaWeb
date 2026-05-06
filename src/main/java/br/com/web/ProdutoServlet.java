package br.com.web;

import br.com.dao.CategoriaDAO;
import br.com.dao.ProdutoDAO;
import br.com.model.Categoria;
import br.com.model.Produto;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet responsável pelo CRUD completo de Produtos.
 *
 * Mapeamento: /produtos
 *
 * Parâmetro de controle → "acao":
 *   (vazio ou "listar") → consulta todos os produtos
 *   "novo"              → abre formulário vazio (inclusão)
 *   "editar"            → abre formulário preenchido (alteração)
 *   "excluir"           → exclui e redireciona para a consulta
 *
 * POST → salva (inserir ou atualizar) e redireciona para consulta.
 *
 * @author SENAI TDES 2024/1 M1
 */
@WebServlet("/produtos")
public class ProdutoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // DAOs instanciados uma vez (sem estado, thread-safe para leitura)
    private final ProdutoDAO   produtoDAO   = new ProdutoDAO();
    private final CategoriaDAO categoriaDAO = new CategoriaDAO();

    // ----------------------------------------------------------------
    // GET – controla a navegação pelo parâmetro "acao"
    // ----------------------------------------------------------------

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String acao = request.getParameter("acao");

        // Se acao não veio ou veio como "listar", exibe a consulta
        if (acao == null || acao.equals("listar")) {
            listar(request, response);
            return;
        }

        switch (acao) {
            case "novo":
                abrirFormularioNovo(request, response);
                break;
            case "editar":
                abrirFormularioEdicao(request, response);
                break;
            case "excluir":
                excluir(request, response);
                break;
            default:
                listar(request, response);
                break;
        }
    }

    // ----------------------------------------------------------------
    // POST – recebe os dados do formulário e salva no banco
    // ----------------------------------------------------------------

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Garante que os parâmetros virão em UTF-8
        request.setCharacterEncoding("UTF-8");

        // Lê os parâmetros do formulário
        String idProdutoStr    = request.getParameter("idProduto");
        String nomeProduto     = request.getParameter("nomeProduto");
        String precoStr        = request.getParameter("preco");
        String estoqueStr      = request.getParameter("estoque");
        String idCategoriaStr  = request.getParameter("idCategoria");

        // Monta o objeto Produto com os dados recebidos
        Produto produto = new Produto();
        produto.setNome_Produto(nomeProduto);
        produto.setPreco(Double.parseDouble(precoStr.replace(",", ".")));
        produto.setEstoque(Double.parseDouble(estoqueStr.replace(",", ".")));
        produto.setId_Categoria(Integer.parseInt(idCategoriaStr));

        if (idProdutoStr == null || idProdutoStr.isBlank()) {
            // ID não veio → é uma INCLUSÃO
            produtoDAO.inserir(produto);
        } else {
            // ID veio → é uma ALTERAÇÃO
            produto.setId_Produto(Integer.parseInt(idProdutoStr));
            produtoDAO.atualizar(produto);
        }

        // Após salvar, retorna automaticamente à consulta (RF08)
        response.sendRedirect(request.getContextPath() + "/produtos");
    }

    // ----------------------------------------------------------------
    // Métodos auxiliares privados
    // ----------------------------------------------------------------

    /**
     * Lista todos os produtos e encaminha para a view de consulta.
     */
    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Produto> produtos = produtoDAO.listar();
        request.setAttribute("listaProdutos", produtos);
        request.getRequestDispatcher("/WEB-INF/views/produto-consulta.jsp")
               .forward(request, response);
    }

    /**
     * Abre o formulário vazio para inclusão de novo produto.
     * Carrega também a lista de categorias para o <select>.
     */
    private void abrirFormularioNovo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Categoria> categorias = categoriaDAO.listar();
        request.setAttribute("listaCategorias", categorias);
        // produto não é setado → JSP detecta ausência e exibe "Incluir"
        request.getRequestDispatcher("/WEB-INF/views/produto-form.jsp")
               .forward(request, response);
    }

    /**
     * Busca o produto pelo ID e abre o formulário preenchido para edição.
     */
    private void abrirFormularioEdicao(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Produto produto = produtoDAO.buscarPorId(id);

        List<Categoria> categorias = categoriaDAO.listar();

        request.setAttribute("produto", produto);
        request.setAttribute("listaCategorias", categorias);
        request.getRequestDispatcher("/WEB-INF/views/produto-form.jsp")
               .forward(request, response);
    }

    /**
     * Exclui o produto e redireciona para a consulta.
     */
    private void excluir(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        produtoDAO.excluir(id);
        // Após excluir, retorna à consulta (RF08)
        response.sendRedirect(request.getContextPath() + "/produtos");
    }
}