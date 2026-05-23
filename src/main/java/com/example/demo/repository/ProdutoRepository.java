package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.Produto;
import com.example.demo.controller.ProdutoEstatistica;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
	List<Produto> findByCategoriaId(Long id);
	
	@Query("SELECT new com.example.demo.controller.ProdutoEstatistica(p.nome, p.stock) " +
	           "FROM Produto p WHERE p.stock < 10")
	    List<ProdutoEstatistica> stockMenDez();
}



