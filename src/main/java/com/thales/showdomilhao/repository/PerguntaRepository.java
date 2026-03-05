package com.thales.showdomilhao.repository;

/**
 * @author Thales Monteiro
 * @since 2026
 */
import com.thales.showdomilhao.entity.Pergunta;
import com.thales.showdomilhao.enums.Nivel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PerguntaRepository extends JpaRepository<Pergunta, Long> {

    List<Pergunta> findByNivel(Nivel nivel);
}