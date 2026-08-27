package com.example.bibliotecadigital.model;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "reserva")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate dataReserva;

    @Column(nullable = false)
    private Integer posicaoFila;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Status status;

    @Column(nullable = false)
    private LocalDateTime criadoEm;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "livro_id", nullable = false)
    private Livro livro;

    @PrePersist
    public void prePersist() {
        criadoEm = LocalDateTime.now();

        if (dataReserva == null) {
            dataReserva = LocalDate.now();
        }

        if (status == null) {
            status = Status.AGUARDANDO;
        }
    }

    public enum Status {
        AGUARDANDO,
        DISPONIVEL,
        FINALIZADA,
        CANCELADA
    }
}