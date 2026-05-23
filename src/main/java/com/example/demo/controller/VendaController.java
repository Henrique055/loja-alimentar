package com.example.demo.controller;

import com.example.demo.*;
import com.example.demo.repository.*;
import com.example.demo.controller.FaturaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/api/vendas")
public class VendaController {

    @Autowired
    private VendaRepository vendaRepository;

    @Autowired
    private UtilizadorRepository utilizadorRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private FaturaService faturaService;

    @PostMapping
    public ResponseEntity<byte[]> realizarVenda(@RequestBody VendaRequest vendaRequest) {
        // Obter utilizador autenticado
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        Utilizador utilizador = utilizadorRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Utilizador não encontrado"));

        // Criar nova venda
        Venda venda = new Venda();
        venda.setData(LocalDate.now());
        venda.setUtilizador(utilizador);

        List<ItemVenda> itens = new ArrayList<>();

        for (ItemVendaRequest item : vendaRequest.getItens()) {
            Produto produto = produtoRepository.findById(item.getProdutoId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            if (produto.getStock() < item.getQuantidade()) {
                throw new RuntimeException("Estoque insuficiente para o produto: " + produto.getNome());
            }

            produto.setStock(produto.getStock() - item.getQuantidade());
            produtoRepository.save(produto);

            ItemVenda itemVenda = new ItemVenda();
            itemVenda.setProduto(produto);
            itemVenda.setQuantidade(item.getQuantidade());
            itemVenda.setVenda(venda);

            itens.add(itemVenda);
        }

        venda.setItens(itens);
        Venda vendaSalva = vendaRepository.save(venda);

        ByteArrayInputStream pdf = faturaService.gerarFaturaPDF(vendaSalva);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "inline; filename=fatura.pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf.readAllBytes());
    }
}
