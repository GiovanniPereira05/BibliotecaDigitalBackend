package com.example.bibliotecadigital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bibliotecadigital.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long>{
    
}
