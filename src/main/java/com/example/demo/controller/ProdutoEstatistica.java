package com.example.demo.controller;


public class ProdutoEstatistica {
    private String nome;
    private long totalVendido;

    public ProdutoEstatistica(String nome, long totalVendido) {
        this.nome = nome;
        this.totalVendido = totalVendido;
    }

    public String getNome() {
        return nome;
    }

    public long getTotalVendido() {
        return totalVendido;
    }

    public String getTotalFormatado() {
        return totalVendido + " unidades";
    }
    
}
