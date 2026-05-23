package com.example.demo.controller;

public class UtilizadorEstatistica {
    private String username;
    private long totalComprado;

    public UtilizadorEstatistica(String username, long totalComprado) {
        this.username = username;
        this.totalComprado = totalComprado;
    }

    public String getUsername() {
        return username;
    }

    public long getTotalComprado() {
        return totalComprado;
    }

    public String getTotalFormatado() {
        return totalComprado + " itens";
    }
}
