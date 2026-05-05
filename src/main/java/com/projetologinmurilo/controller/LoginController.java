package com.projetologinmurilo.controller;

import java.util.List;
	
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetologinmurilo.entity.Login;
import com.projetologinmurilo.service.LoginService;

@RestController
@RequestMapping("/users")
public class LoginController {

    @Autowired
    private LoginService service;

    @PostMapping
    public Login criar(@RequestBody Login login) {
        return service.salvar(login);
    }

    @GetMapping
    public List<Login> listar() {
        return service.listar();
    }

    @PostMapping("/login")
    public Login fazerLogin(@RequestBody Login login) {
        return service.fazerLogin(
            login.getUsername(),
            login.getPassword()
        );
    }
}