# Biblioteca Digital — Backend

API REST para o sistema de Biblioteca Digital, desenvolvida com **Spring Boot** e **MySQL**.

**Frontend:** [biblioteca-digital-neon-one.vercel.app](https://biblioteca-digital-neon-one.vercel.app)


---

## Tecnologias

- [Spring Boot](https://spring.io/projects/spring-boot) 4.1.1
- Java 21
- Spring Data JPA (Hibernate)
- MySQL Connector/J
- Lombok
- Maven

---

## Estrutura

```
src/main/java/com/example/bibliotecadigital/
├── controller/
│   └── LivroController.java
├── service/
│   └── LivroService.java
├── repository/
│   └── LivroRepository.java
├── model/
│   ├── Livro.java
│   ├── Autor.java
│   ├── Categoria.java
│   ├── Emprestimo.java
│   └── Reserva.java
└── dto/
    └── livro/
        ├── LivroRequisicaoDTO.java
        └── LivroRespostaDTO.java
```

---

## Modelo de dados atual

A entidade central é `Livro`, relacionada a `Autor` e `Categoria` (muitos-para-um) e a `Emprestimo`/`Reserva` (um-para-muitos):

| Campo | Tipo | Observações |
|---|---|---|
| `id` | `Long` | gerado automaticamente |
| `titulo` | `String` | obrigatório |
| `descricao` | `String` | opcional |
| `capa` | `String` | URL da imagem de capa; opcional |
| `exemplares` | `Integer` | total de cópias |
| `disponiveis` | `Integer` | cópias disponíveis no momento |
| `dataCadastro` | `LocalDateTime` | preenchida automaticamente no cadastro |
| `autor` | `Autor` | relação obrigatória |
| `categoria` | `Categoria` | relação obrigatória |


---

## Endpoints


| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/livros` | Lista todos os livros |
| `GET` | `/livros/{id}` | Busca um livro por ID |
| `POST` | `/livros` | Cria um livro (recebe `LivroRequisicaoDTO`) |
| `PUT` | `/livros/{id}` | Atualiza um livro existente |
| `DELETE` | `/livros/{id}` | Remove um livro |
| `GET` | `/livros/buscar?titulo=` | Busca livros por título (parcial) |
| `GET` | `/livros/autor?nome=` | Busca livros por nome do autor |
| `GET` | `/livros/categoria?nome=` | Busca livros por nome da categoria |

### Exemplo de resposta (`GET /livros`)

```json
[
  {
    "id": 1,
    "titulo": "O Hobbit",
    "descricao": "Um hobbit relutante embarca em uma jornada inesperada.",
    "capa": null,
    "exemplares": 4,
    "disponiveis": 2,
    "dataCadastro": "2026-08-15T10:30:00",
    "autor": "J. R. R. Tolkien",
    "categoria": "Fantasia"
  }
]
```

---



## Em desenvolvimento

- [ ] Endpoints para `Autor` e `Categoria` (hoje só existem via relação com `Livro`)
- [ ] Sistema de empréstimos (`Emprestimo`)
- [ ] Sistema de reservas (`Reserva`)

---

Projeto pessoal de estudo 
