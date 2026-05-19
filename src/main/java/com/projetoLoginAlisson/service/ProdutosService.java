package com.projetoLoginAlisson.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetoLoginAlisson.entities.Produtos;
import com.projetoLoginAlisson.repository.ProdutosRepository;

import java.util.List;

@Service
public class ProdutosService {

    @Autowired
    private ProdutosRepository repository;

    public List<Produtos> listar() {
        return repository.findAll();
    }

    public Produtos buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Produtos salvar(Produtos produtos) {
        return repository.save(produtos);
    }

    public Produtos atualizar(Produtos produtos) {
        return repository.save(produtos);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}