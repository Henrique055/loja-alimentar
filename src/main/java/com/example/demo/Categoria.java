package com.example.demo;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Categoria {

    // Define o campo 'id' como a chave primária da entidade
    @Id
    // O valor do 'id' será gerado automaticamente pelo banco de dados
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nome da categoria
    private String nome;

    // Relacionamento um-para-muitos com a entidade Produto
    // 'mappedBy = "categoria"' indica que o lado dono da relação está em Produto
    @OneToMany(mappedBy = "categoria")
    // Evita que a lista de produtos seja serializada no JSON (previne loop infinito)
    @JsonIgnore
    private List<Produto> produtos;

    // Getter para o ID da categoria
    public Long getId() { return id; }

    // Setter para o ID da categoria
    public void setId(Long id) { this.id = id; }

    // Getter para o nome da categoria
    public String getNome() { return nome; }

    // Setter para o nome da categoria
    public void setNome(String nome) { this.nome = nome; }
}
