package br.com.model;

/**
 * Entidade que representa um Produto da loja.
 * Camada: Model (POJO)
 *
 * @author SENAI TDES 2024/1 M1
 */
public class Produto {

    private Integer  id_Produto;
    private String   nome_Produto;
    private double   preco;
    private double   estoque;
    private int      id_Categoria;

    /**
     * Referência ao objeto Categoria – preenchido pelo DAO via JOIN.
     * Usado apenas nas telas de consulta (exibe o nome da categoria).
     */
    private Categoria categoria;

    // ---- Construtor padrão ----
    public Produto() {
    }

    // ---- Construtor completo (sem categoria) ----
    public Produto(Integer id_Produto, String nome_Produto,
                   double preco, double estoque, int id_Categoria) {
        this.id_Produto   = id_Produto;
        this.nome_Produto = nome_Produto;
        this.preco        = preco;
        this.estoque      = estoque;
        this.id_Categoria = id_Categoria;
    }

    // ---- Getters e Setters ----

    public Integer getId_Produto() {
        return id_Produto;
    }

    public void setId_Produto(Integer id_Produto) {
        this.id_Produto = id_Produto;
    }

    public String getNome_Produto() {
        return nome_Produto;
    }

    public void setNome_Produto(String nome_Produto) {
        this.nome_Produto = nome_Produto;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getEstoque() {
        return estoque;
    }

    public void setEstoque(double estoque) {
        this.estoque = estoque;
    }

    public int getId_Categoria() {
        return id_Categoria;
    }

    public void setId_Categoria(int id_Categoria) {
        this.id_Categoria = id_Categoria;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}