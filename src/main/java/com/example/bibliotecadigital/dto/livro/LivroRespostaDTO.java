package com.example.bibliotecadigital.dto.livro;

import java.time.LocalDateTime;
import com.example.bibliotecadigital.model.Livro;

public record LivroRespostaDTO(
        Long id,
        String titulo,
        String descricao,
        String capa,
        Integer exemplares,
        Integer disponiveis,
        LocalDateTime dataCadastro,
        String autor,
        String categoria
    ) {
    public static LivroRespostaDTO fromEntity(Livro livro) {
        return new LivroRespostaDTO(
            livro.getId(),
            livro.getTitulo(),
            livro.getDescricao(),
            livro.getCapa(),
            livro.getExemplares(),
            livro.getDisponiveis(),
            livro.getDataCadastro(),
            livro.getAutor().getNome(),
            livro.getCategoria().getNome()
        );
    }
}