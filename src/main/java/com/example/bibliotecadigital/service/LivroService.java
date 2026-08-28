package com.example.bibliotecadigital.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.bibliotecadigital.dto.livro.LivroRequisicaoDTO;
import com.example.bibliotecadigital.repository.LivroRepository;
import com.example.bibliotecadigital.repository.AutorRepository;
import com.example.bibliotecadigital.repository.CategoriaRepository;
import com.example.bibliotecadigital.model.Autor;
import com.example.bibliotecadigital.model.Livro;
import com.example.bibliotecadigital.model.Categoria;

@Service
public class LivroService {
    
    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final CategoriaRepository categoriaRepository;

    public LivroService(
        LivroRepository repository,
        AutorRepository autorRepository,
        CategoriaRepository categoriaRepository) {

    this.livroRepository = repository;
    this.autorRepository = autorRepository;
    this.categoriaRepository = categoriaRepository;
}


        public List<Livro> listarTodos(){
        return livroRepository.findAll();
    }

    public Livro buscarPorId(long id){
        return livroRepository.findById(id).orElse(null);
    }

    public Livro criar(LivroRequisicaoDTO dto) {

        Autor autor = autorRepository
                .findById(dto.autorId())
                .orElse(null);

        Categoria categoria = categoriaRepository
                .findById(dto.categoriaId())
                .orElse(null);

        if (autor == null || categoria == null) {
            return null;
        }

        Livro livro = new Livro();

        livro.setTitulo(dto.titulo());
        livro.setDescricao(dto.descricao());
        livro.setCapa(dto.capa());
        livro.setExemplares(dto.exemplares());

        livro.setAutor(autor);
        livro.setCategoria(categoria);

        return livroRepository.save(livro);
    }

    public Livro atualizar(Long id, LivroRequisicaoDTO dto) {

        return livroRepository.findById(id).map(existing -> {

            Autor autor = autorRepository
                    .findById(dto.autorId())
                    .orElse(null);

            Categoria categoria = categoriaRepository
                    .findById(dto.categoriaId())
                    .orElse(null);

            if (autor == null || categoria == null) {
                return null;
            }

            existing.setTitulo(dto.titulo());
            existing.setDescricao(dto.descricao());
            existing.setCapa(dto.capa());
            existing.setExemplares(dto.exemplares());

            existing.setAutor(autor);
            existing.setCategoria(categoria);

            return livroRepository.save(existing);

        }).orElse(null);
    }

    public boolean excluir(Long id) {

        if (livroRepository.existsById(id)) {
            livroRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public List<Livro> buscarPorTitulo(String titulo) {
        return livroRepository.findByTitulo(titulo);
    }
    
    public List<Livro> buscarPorAutor(String nome) {
        return livroRepository.findByAutorNome(nome);
    }
    
    public List<Livro> buscarPorCategoria(String nome) {
        return livroRepository.findByCategoriaNome(nome);
    }
}
