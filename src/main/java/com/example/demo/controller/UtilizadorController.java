package com.example.demo.controller;

import com.example.demo.Utilizador;
import com.example.demo.repository.UtilizadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UtilizadorController {

    @Autowired
    private UtilizadorRepository UtilizadorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Endpoint para registrar um novo utilizador
    @PostMapping("/register")
    public String register(@RequestBody Utilizador user) {
        // Verifica se o nome de utilizador já existe
        if (UtilizadorRepository.findByUsername(user.getUsername()) != null) {
            return "Utilizador já existe!";
        }

        // Codifica a senha antes de salvar
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        UtilizadorRepository.save(user);

        return "Utilizador registado com sucesso!";
    }

    // Endpoint para retornar os dados do utilizador atualmente autenticado
    @GetMapping("/api/utilizador/logado")
    public ResponseEntity<Utilizador> utilizadorLogado() {
        // Obtém o contexto de autenticação atual
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        // Busca o utilizador pelo username
        Utilizador user = UtilizadorRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Utilizador não encontrado"));

        return ResponseEntity.ok(user);
    }
}
