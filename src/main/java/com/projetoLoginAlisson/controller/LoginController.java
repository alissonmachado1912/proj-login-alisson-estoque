package com.projetoLoginAlisson.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;      
import org.springframework.http.ResponseEntity;  
import org.springframework.web.bind.annotation.*;

import com.projetoLoginAlisson.entities.Login;
import com.projetoLoginAlisson.service.LoginService;

import java.util.List;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class LoginController {

    @Autowired
    private LoginService service;

    @GetMapping
    public List<Login> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Login buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Login salvar(@RequestBody Login login) {
        return service.salvar(login);
    }

    @PutMapping
    public Login atualizar(@RequestBody Login login) {
        return service.atualizar(login);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    @PostMapping("/auth")
    public ResponseEntity<Login> authenticate(@RequestBody Login loginDetails) {
        Login authenticatedUser = service.authenticate(loginDetails.getUsername(), loginDetails.getPassword());

        if (authenticatedUser != null) {
            // Retorna 200 OK com os dados do usuário (sem a senha)
            authenticatedUser.setPassword(null); 
            return ResponseEntity.ok(authenticatedUser);
        }

        // Retorna 401 Unauthorized se as credenciais estiverem incorretas
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
}