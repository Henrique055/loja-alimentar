package com.example.demo.controller;

public class ItemVendaRequest {

    // ID do produto a ser adicionado à venda
    private Long produtoId;

    // Quantidade desse produto na venda
    private int quantidade;

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}
