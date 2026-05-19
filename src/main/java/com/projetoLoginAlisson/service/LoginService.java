package com.projetoLoginAlisson.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetoLoginAlisson.entities.Login;
import com.projetoLoginAlisson.repository.LoginRepository;

import java.util.List;

@Service
public class LoginService {

    @Autowired
    private LoginRepository repository;
    
    public Login authenticate(String username, String password) {
        Login user = repository.findByUsername(username);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public List<Login> listar() {
        return repository.findAll();
    }

    public Login buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Login salvar(Login login) {
        return repository.save(login);
    }

    public Login atualizar(Login login) {
        if (login.getId() != null && repository.existsById(login.getId())) {
            return repository.save(login);
        }
        return null; 
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}