package com.projetoLoginAlisson.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.projetoLoginAlisson.entities.Produtos;
import com.projetoLoginAlisson.service.ProdutosService;

import java.util.List;

@RestController
@RequestMapping("/produtos")
@CrossOrigin("*")
public class ProdutosController {

    @Autowired
    private ProdutosService service;

    @GetMapping
    public List<Produtos> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Produtos buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Produtos salvar(@RequestBody Produtos produtos) {
        return service.salvar(produtos);
    }

    @PutMapping
    public Produtos atualizar(@RequestBody Produtos produtos) {
        return service.atualizar(produtos);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}