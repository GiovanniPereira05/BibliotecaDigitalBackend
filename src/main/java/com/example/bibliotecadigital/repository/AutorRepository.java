package com.example.bibliotecadigital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bibliotecadigital.model.Autor;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    
}
