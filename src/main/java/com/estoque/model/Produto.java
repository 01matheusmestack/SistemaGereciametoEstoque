package com.estoque.model;

/**
 * Classe modelo que representa um Produto do estoque.
 * É apenas um "molde" com os dados: não acessa banco nem imprime nada.
 */
public class Produto {

    private int id;
    private String nome;
    private String categoria;
    private int quantidade;
    private double precoUnitario;

    // Construtor usado ao CRIAR um produto novo (ainda sem id, o banco gera)
    public Produto(String nome, String categoria, int quantidade, double precoUnitario) {
        this.nome = nome;
        this.categoria = categoria;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    // Construtor usado ao LER um produto que já existe no banco (já tem id)
    public Produto(int id, String nome, String categoria, int quantidade, double precoUnitario) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    // Getters e Setters (permitem ler/alterar os atributos privados)
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public double getValorTotalEmEstoque() {
        return quantidade * precoUnitario;
    }

    // Define como o produto aparece quando é impresso (ex: em uma lista)
    @Override
    public String toString() {
        return String.format(
                "ID: %-4d | %-25s | Categoria: %-15s | Qtd: %-6d | Preço Unit.: R$ %-10.2f | Total: R$ %.2f",
                id, nome, categoria, quantidade, precoUnitario, getValorTotalEmEstoque()
        );
    }
}
