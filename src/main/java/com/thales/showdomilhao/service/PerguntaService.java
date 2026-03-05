package com.thales.showdomilhao.service;

/**
 * @author Thales Monteiro
 * @since 2026
 */
import com.thales.showdomilhao.entity.Pergunta;
import com.thales.showdomilhao.enums.Nivel;
import com.thales.showdomilhao.repository.PerguntaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerguntaService {

    private final PerguntaRepository repository;

    public PerguntaService(PerguntaRepository repository) {
        this.repository = repository;
    }

    public Pergunta salvar(Pergunta pergunta) {
        return repository.save(pergunta);
    }

    public List<Pergunta> buscarPorNivel(Nivel nivel) {
        return repository.findByNivel(nivel);
    }

    public List<Pergunta> listarTodas() {
        return repository.findAll();
    }
}