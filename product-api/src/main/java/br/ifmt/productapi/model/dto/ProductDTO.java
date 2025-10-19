package br.ifmt.productapi.model.dto;

import br.ifmt.productapi.model.Category;

public class ProductDTO {
    private String productIdentifier;
    private String nome;
    private Double preco;
    private String descricao;
    private Category category;

    public String getProductIdentifier() { return productIdentifier; }
    public void setProductIdentifier(String productIdentifier) { this.productIdentifier = productIdentifier; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}
