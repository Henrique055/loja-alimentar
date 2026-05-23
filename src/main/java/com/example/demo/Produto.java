package com.example.demo;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
public class Produto {

    // Chave primária da entidade, gerada automaticamente
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nome do produto
    private String nome;

    // Descrição do produto
    private String descricao;

    // Preço unitário do produto
    private double preco;

    // Quantidade disponível em estoque
    private int stock;

    // Muitos produtos podem pertencer a uma mesma categoria
    @ManyToOne
    @JoinColumn(name = "categoria_id") // Nome da coluna de chave estrangeira no banco
    @JsonIgnoreProperties("produtos") // Evita recursão infinita ao serializar a categoria
    private Categoria categoria;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
}
