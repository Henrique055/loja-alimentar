package com.example.demo.controller;

import com.example.demo.Categoria;
import com.example.demo.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaRepository categoriaRepository;

    // Retorna todas as categorias registradas no banco de dados
    @GetMapping
    public List<Categoria> listarTodas() {
        return categoriaRepository.findAll();
    }

    // Adiciona uma nova categoria via requisição POST
    @PostMapping
    public Categoria adicionar(@RequestBody Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    // Atualiza uma categoria existente, identificada pelo ID
    @PutMapping("/{id}")
    public Categoria atualizar(@PathVariable Long id, @RequestBody Categoria categoriaAtualizada) {
        return categoriaRepository.findById(id).map(categoria -> {
            categoria.setNome(categoriaAtualizada.getNome()); // Atualiza apenas o nome
            return categoriaRepository.save(categoria); // Salva a categoria atualizada
        }).orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
    }

    // Remove a categoria com o ID fornecido
    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id) {
        categoriaRepository.deleteById(id);
    }
}
