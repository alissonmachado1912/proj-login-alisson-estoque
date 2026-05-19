package com.projetoLoginAlisson.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetoLoginAlisson.entities.Estoque;
import com.projetoLoginAlisson.repository.EstoqueRepository;

@Service
public class EstoqueService {

    @Autowired
    private EstoqueRepository repository;

    public Estoque salvar(Estoque estoque) {
        return repository.save(estoque);
    }

    public List<Estoque> listar() {
        return repository.findAll();
    }

    public Estoque buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Estoque atualizar(Estoque estoque) {
        return repository.save(estoque);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}