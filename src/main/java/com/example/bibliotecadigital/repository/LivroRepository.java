package com.example.bibliotecadigital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bibliotecadigital.model.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long>{
    List<Livro> findByTitulo(String titulo);

    List<Livro> findByAutorNome(String nome);

    List<Livro> findByCategoriaNome(String nome);
}

