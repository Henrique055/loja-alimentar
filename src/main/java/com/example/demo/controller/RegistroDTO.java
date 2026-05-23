package com.example.demo.controller;

public class RegistroDTO {
    private String username;
    private String password;

    public RegistroDTO() {}  // ← obrigatório para o Spring

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
