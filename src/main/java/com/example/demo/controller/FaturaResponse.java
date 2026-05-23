package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

public class FaturaResponse {

    // Nome do cliente (utilizador) associado à fatura
    private String cliente;

    // Data da venda/fatura
    private LocalDate data;

    // Lista de itens da fatura (nome, quantidade e preço)
    private List<ItemFatura> produtos;

    // Valor total da fatura
    private double total;

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public List<ItemFatura> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<ItemFatura> produtos) {
        this.produtos = produtos;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    // Classe interna representando um item individual da fatura
    public static class ItemFatura {

        // Nome do produto vendido
        private String nome;

        // Quantidade vendida do produto
        private int quantidade;

        // Preço unitário do produto
        private double preco;

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public int getQuantidade() {
            return quantidade;
        }

        public void setQuantidade(int quantidade) {
            this.quantidade = quantidade;
        }

        public double getPreco() {
            return preco;
        }

        public void setPreco(double preco) {
            this.preco = preco;
        }
    }
}
