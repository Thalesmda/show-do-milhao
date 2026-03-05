package com.thales.showdomilhao.service;

/**
 * @author Thales Monteiro
 * @since 2026
 */
import com.thales.showdomilhao.dto.RespostaDTO;
import com.thales.showdomilhao.entity.*;
import com.thales.showdomilhao.enums.Nivel;
import com.thales.showdomilhao.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class JogoService {

    private final JogoRepository jogoRepository;
    private final PerguntaRepository perguntaRepository;

    public JogoService(JogoRepository jogoRepository,
                       PerguntaRepository perguntaRepository) {
        this.jogoRepository = jogoRepository;
        this.perguntaRepository = perguntaRepository;
    }

    public Jogo iniciarJogo(String nome) {

        Jogo jogo = new Jogo();
        jogo.setNomeJogador(nome);
        jogo.setEtapaAtual(1);
        jogo.setValorAcumulado(0);

        Pergunta primeiraPergunta = sortearPergunta(Nivel.FACIL);
        jogo.setPerguntaAtual(primeiraPergunta);

        return jogoRepository.save(jogo);
    }

    private Pergunta sortearPergunta(Nivel nivel) {
        List<Pergunta> perguntas = perguntaRepository.findByNivel(nivel);
        return perguntas.get(new Random().nextInt(perguntas.size()));
    }
    public RespostaDTO responder(Long jogoId, String respostaJogador) {

        Jogo jogo = jogoRepository.findById(jogoId)
                .orElseThrow(() -> new RuntimeException("Jogo não encontrado"));

        if (!jogo.isAtivo()) {
            throw new RuntimeException("Jogo já finalizado");
        }

        Pergunta pergunta = jogo.getPerguntaAtual();

        boolean acertou = pergunta.getRespostaCorreta()
                .equalsIgnoreCase(respostaJogador);

        if (acertou) {

            jogo.setValorAcumulado(
                    jogo.getValorAcumulado() + calcularPremio(jogo.getEtapaAtual())
            );

            jogo.setEtapaAtual(jogo.getEtapaAtual() + 1);

            if (jogo.getEtapaAtual() > 17) {
                jogo.setAtivo(false);
            } else {
                Nivel proximoNivel = definirNivel(jogo.getEtapaAtual());
                Pergunta novaPergunta = sortearPergunta(proximoNivel);
                jogo.setPerguntaAtual(novaPergunta);
            }

        } else {

            jogo.setValorAcumulado(0);
            jogo.setAtivo(false);
        }

        jogoRepository.save(jogo);

        return new RespostaDTO(
                acertou,
                jogo.isAtivo(),
                jogo.getValorAcumulado()
        );
    }

    private double calcularPremio(int etapa) {

        switch (etapa) {
            case 1: return 1000;
            case 2: return 2000;
            case 3: return 3000;
            case 4: return 5000;
            case 5: return 10000;
            case 6: return 20000;
            case 7: return 30000;
            case 8: return 50000;
            case 9: return 100000;
            case 10: return 200000;
            case 11: return 300000;
            case 12: return 400000;
            case 13: return 500000;
            case 14: return 600000;
            case 15: return 700000;
            case 16: return 800000;
            case 17: return 1000000;
            default: return 0;
        }
    }

    private Nivel definirNivel(int etapa) {
        if (etapa <= 5) return Nivel.FACIL;
        if (etapa <= 10) return Nivel.MEDIO;
        if (etapa <= 15) return Nivel.DIFICIL;
        return Nivel.MILHAO;
    }
    public Jogo buscarPorId(Long id) {
        return jogoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jogo não encontrado"));
    }


}