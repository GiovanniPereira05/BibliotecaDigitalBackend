package com.example.bibliotecadigital.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.bibliotecadigital.dto.livro.LivroRequisicaoDTO;
import com.example.bibliotecadigital.dto.livro.LivroRespostaDTO;
import com.example.bibliotecadigital.model.Livro;
import com.example.bibliotecadigital.service.LivroService;

@RestController
@RequestMapping("/livros")
@CrossOrigin(origins = "https://biblioteca-digital-neon-one.vercel.app")
public class LivroController {

    private final LivroService service;

    public LivroController(LivroService service) {
        this.service = service;
    }

    // GET /livros
    @GetMapping
    public ResponseEntity<List<LivroRespostaDTO>> listarTodos() {
        List<LivroRespostaDTO> livros = service.listarTodos()
                .stream()
                .map(LivroRespostaDTO::fromEntity)
                .toList();

        return ResponseEntity.ok(livros);
    }

    // GET /livros/{id}
    @GetMapping("/{id}")
    public ResponseEntity<LivroRespostaDTO> buscarPorId(@PathVariable Long id) {

        Livro livro = service.buscarPorId(id);

        if (livro == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(LivroRespostaDTO.fromEntity(livro));
    }

    // POST /livros
    @PostMapping
    public ResponseEntity<LivroRespostaDTO> criar(
            @RequestBody LivroRequisicaoDTO dto) {

        Livro livro = service.criar(dto);

        if (livro == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(LivroRespostaDTO.fromEntity(livro));
    }

    // PUT /livros/{id}
    @PutMapping("/{id}")
    public ResponseEntity<LivroRespostaDTO> atualizar(
            @PathVariable Long id,
            @RequestBody LivroRequisicaoDTO dto) {

        Livro livro = service.atualizar(id, dto);

        if (livro == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(LivroRespostaDTO.fromEntity(livro));
    }

    // DELETE /livros/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        boolean excluido = service.excluir(id);

        if (!excluido) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    // GET /livros/buscar?titulo=
    @GetMapping("/buscar")
    public ResponseEntity<List<LivroRespostaDTO>> buscarPorTitulo(
            @RequestParam String titulo) {

        List<LivroRespostaDTO> livros = service.buscarPorTitulo(titulo)
                .stream()
                .map(LivroRespostaDTO::fromEntity)
                .toList();

        return ResponseEntity.ok(livros);
    }

    // GET /livros/autor?nome=
    @GetMapping("/autor")
    public ResponseEntity<List<LivroRespostaDTO>> buscarPorAutor(
            @RequestParam String nome) {

        List<LivroRespostaDTO> livros = service.buscarPorAutor(nome)
                .stream()
                .map(LivroRespostaDTO::fromEntity)
                .toList();

        return ResponseEntity.ok(livros);
    }

    // GET /livros/categoria?nome=
    @GetMapping("/categoria")
    public ResponseEntity<List<LivroRespostaDTO>> buscarPorCategoria(
            @RequestParam String nome) {

        List<LivroRespostaDTO> livros = service.buscarPorCategoria(nome)
                .stream()
                .map(LivroRespostaDTO::fromEntity)
                .toList();

        return ResponseEntity.ok(livros);
    }
}