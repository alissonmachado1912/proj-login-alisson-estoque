package com.projetoLoginAlisson.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoLoginAlisson.entities.Produtos;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {
}