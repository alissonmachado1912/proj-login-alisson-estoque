package com.projetoLoginAlisson.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoLoginAlisson.entities.Estoque;

public interface EstoqueRepository extends JpaRepository<Estoque, Long> {

}