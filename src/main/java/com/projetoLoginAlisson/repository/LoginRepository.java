package com.projetoLoginAlisson.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoLoginAlisson.entities.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {
    Login findByUsername(String username);
}