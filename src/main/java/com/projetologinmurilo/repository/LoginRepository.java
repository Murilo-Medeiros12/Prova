package com.projetologinmurilo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetologinmurilo.entity.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {

	Login findByUsernameAndPassword(String username, String password);
}