package com.projetologinmurilo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetologinmurilo.entity.Login;
import com.projetologinmurilo.repository.LoginRepository;

@Service
public class LoginService {

    @Autowired
    private LoginRepository repository;

    public Login salvar(Login login) {
        return repository.save(login);
    }

    public List<Login> listar() {
        return repository.findAll();
    }
	public Login fazerLogin(String username, String password) {
	    return repository.findByUsernameAndPassword(username, password);
	}
}