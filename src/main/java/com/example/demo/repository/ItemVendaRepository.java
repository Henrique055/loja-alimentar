package com.example.demo.repository;

import com.example.demo.ItemVenda;

import com.example.demo.controller.FaturamentoEstatistica;
import com.example.demo.controller.ProdutoEstatistica;
import com.example.demo.controller.UtilizadorEstatistica;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemVendaRepository extends JpaRepository<ItemVenda, Long> {

    // Produtos mais vendidos
    @Query("SELECT new com.example.demo.controller.ProdutoEstatistica(p.nome, SUM(iv.quantidade)) " +
           "FROM ItemVenda iv JOIN iv.produto p " +
           "GROUP BY p.nome ORDER BY SUM(iv.quantidade) DESC")
    List<ProdutoEstatistica> produtosMaisVendidos();

    // Melhores utilizadores (antigos 'clientes')
    @Query("SELECT new com.example.demo.controller.UtilizadorEstatistica(u.username, SUM(iv.quantidade)) " +
           "FROM ItemVenda iv JOIN iv.venda v JOIN v.utilizador u " +
           "GROUP BY u.username ORDER BY SUM(iv.quantidade) DESC")
    List<UtilizadorEstatistica> melhoresUtilizadores();

    // Produtos menos vendidos
    @Query("SELECT new com.example.demo.controller.ProdutoEstatistica(p.nome, SUM(iv.quantidade)) " +
           "FROM ItemVenda iv JOIN iv.produto p " +
           "GROUP BY p.nome ORDER BY SUM(iv.quantidade) ASC")
    List<ProdutoEstatistica> produtosMenosVendidos();

    // Faturamento por dia
    @Query("SELECT new com.example.demo.controller.FaturamentoEstatistica(v.data, SUM(p.preco * iv.quantidade)) " +
           "FROM ItemVenda iv JOIN iv.venda v JOIN iv.produto p " +
           "GROUP BY v.data ORDER BY v.data DESC")
    List<FaturamentoEstatistica> faturamentoPorDia();

    // Faturamento por mês e ano (query nativa)
    @Query(value = "SELECT DATE(v.data) AS data, SUM(p.preco * iv.quantidade) AS total " +
                   "FROM item_venda iv " +
                   "JOIN venda v ON iv.venda_id = v.id " +
                   "JOIN produto p ON iv.produto_id = p.id " +
                   "WHERE MONTH(v.data) = :mes AND YEAR(v.data) = :ano " +
                   "GROUP BY DATE(v.data) ORDER BY data DESC",
           nativeQuery = true)
    List<Object[]> faturamentoPorMesEAno(@Param("mes") int mes, @Param("ano") int ano);

    // Faturamento por ano (query nativa)
    @Query(value = "SELECT DATE(v.data) AS data, SUM(p.preco * iv.quantidade) AS total " +
                   "FROM item_venda iv " +
                   "JOIN venda v ON iv.venda_id = v.id " +
                   "JOIN produto p ON iv.produto_id = p.id " +
                   "WHERE YEAR(v.data) = :ano " +
                   "GROUP BY DATE(v.data) ORDER BY data DESC",
           nativeQuery = true)
    List<Object[]> faturamentoPorAno(@Param("ano") int ano);

    // Faturamento total (query nativa)
    @Query(value = "SELECT SUM(p.preco * iv.quantidade) FROM item_venda iv " +
                   "JOIN venda v ON iv.venda_id = v.id " +
                   "JOIN produto p ON iv.produto_id = p.id",
           nativeQuery = true)
    Double faturamentoTotal();
}
