package com.projetologinmurilo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetologinmurilo.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}