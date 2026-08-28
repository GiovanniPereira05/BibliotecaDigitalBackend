package com.example.bibliotecadigital.dto.livro;

public record LivroRequisicaoDTO(
    String titulo,
    String descricao,
    String capa,
    Integer exemplares,
    Long autorId,
    Long categoriaId
    
) {}
