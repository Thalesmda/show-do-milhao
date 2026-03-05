package com.thales.showdomilhao.entity;

/**
 * @author Thales Monteiro
 * @since 2026
 */
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "jogos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeJogador;

    private int etapaAtual; // 1 a 17

    private double valorAcumulado;

    private int pulosRestantes = 3;

    private boolean universitariosDisponivel = true;

    private boolean cartasDisponivel = true;

    private boolean ativo = true;

    @ManyToOne
    @JoinColumn(name = "pergunta_atual_id")
    private Pergunta perguntaAtual;
}