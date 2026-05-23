package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.ItemVenda;
import com.example.demo.Produto;
import com.example.demo.Venda;
import com.example.demo.repository.ProdutoRepository;
import com.example.demo.repository.VendaRepository;

@Service
public class VendaService {

    @Autowired
    private VendaRepository vendaRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    public Venda salvarVenda(Venda venda) {
        for (ItemVenda item : venda.getItens()) {
            Produto produto = item.getProduto();

            // Atualiza stock
            int novoStock = produto.getStock() - item.getQuantidade();
            if (novoStock < 0) {
                throw new IllegalArgumentException("Stock insuficiente para o produto: " + produto.getNome());
            }

            produto.setStock(novoStock);
            produtoRepository.save(produto); // persiste o stock atualizado
        }

        return vendaRepository.save(venda);
    }
}
