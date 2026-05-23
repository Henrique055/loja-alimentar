package com.example.demo.controller;

import com.example.demo.Utilizador;
import com.example.demo.repository.UtilizadorRepository;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*") // Permite chamadas de qualquer origem (útil para aplicações frontend separadas)
@RestController
@RequestMapping("/api")
public class RegistroController {

    @Autowired
    private UtilizadorRepository utilizadorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Endpoint para criar novo utilizador (registro)
    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@RequestBody RegistroDTO dto) {
        // Verifica se já existe um utilizador com o mesmo username
        if (utilizadorRepository.findByUsername(dto.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Utilizador já existe");
        }

        // Cria novo utilizador com username e password codificada
        Utilizador utilizador = new Utilizador();
        utilizador.setUsername(dto.getUsername());
        utilizador.setPassword(passwordEncoder.encode(dto.getPassword()));
        utilizador.setRole("USER"); // Define papel padrão como USER

        utilizadorRepository.save(utilizador);

        System.out.println("SALVO: " + utilizador.getUsername());

        return ResponseEntity.ok("Conta criada com sucesso");
    }
}
