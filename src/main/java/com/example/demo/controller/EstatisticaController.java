package com.example.demo.controller;

import com.example.demo.repository.ItemVendaRepository;
import com.example.demo.repository.ProdutoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/estatisticas")
public class EstatisticaController {

    @Autowired
    private ItemVendaRepository itemVendaRepository;
    
    // Retorna os produtos mais vendidos com base nos dados dos itens de venda
    @GetMapping("/produtos-mais-vendidos")
    public List<ProdutoEstatistica> maisVendidos() {
        return itemVendaRepository.produtosMaisVendidos();
    }

    // Retorna os produtos menos vendidos
    @GetMapping("/produtos-menos-vendidos")
    public List<ProdutoEstatistica> menosVendidos() {
        return itemVendaRepository.produtosMenosVendidos();
    }

    // Retorna os melhores clientes (utilizadores que mais compraram)
    @GetMapping("/melhores-clientes")
    public List<UtilizadorEstatistica> melhoresClientes() {
        return itemVendaRepository.melhoresUtilizadores();
    }

    // Soma o total de faturamento do dia (baseado nos dados da query)
    @GetMapping("/faturamento-dia")
    public String faturamentoPorDia() {
        double total = itemVendaRepository.faturamentoPorDia().stream()
            .mapToDouble(FaturamentoEstatistica::getTotal)
            .sum();
        return String.format("Total: %.2f €", total);
    }

    // Calcula o total de faturamento de um mês e ano específicos
    @GetMapping("/faturamento-mes")
    public String faturamentoPorMesEAno(@RequestParam int mes, @RequestParam int ano) {
        double total = itemVendaRepository.faturamentoPorMesEAno(mes, ano).stream()
            .mapToDouble(row -> ((Number) row[1]).doubleValue())
            .sum();
        return String.format("Total: %.2f €", total);
    }

    // Calcula o total de faturamento de um ano específico
    @GetMapping("/faturamento-ano")
    public String faturamentoPorAno(@RequestParam int ano) {
        double total = itemVendaRepository.faturamentoPorAno(ano).stream()
            .mapToDouble(row -> ((Number) row[1]).doubleValue())
            .sum();
        return String.format("Total: %.2f €", total);
    }

    // Retorna o faturamento total de todas as vendas
    @GetMapping("/faturamento-total")
    public String faturamentoTotal() {
        Double total = itemVendaRepository.faturamentoTotal();
        if (total == null) {
            total = 0.0; // Evita erro caso não haja registros
        }
        return String.format("Total: %.2f €", total);
    }
    
    @Autowired
    private ProdutoRepository produtoRepository;
    
    @GetMapping("/stock-menor-dez")
    public List<ProdutoEstatistica> stockMenDez() {
        return produtoRepository.stockMenDez();
    }
}
