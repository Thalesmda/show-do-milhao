package com.thales.showdomilhao.entity;

/**
 * @author Thales Monteiro
 * @since 2026
 */
import com.thales.showdomilhao.enums.Nivel;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "perguntas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Pergunta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String enunciado;

    private String alternativaA;
    private String alternativaB;
    private String alternativaC;
    private String alternativaD;

    private String respostaCorreta;

    @Enumerated(EnumType.STRING)
    private Nivel nivel;
}