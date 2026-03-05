package com.thales.showdomilhao.controller;

/**
 * @author Thales Monteiro
 * @since 2026
 */
import com.thales.showdomilhao.entity.Pergunta;
import com.thales.showdomilhao.enums.Nivel;
import com.thales.showdomilhao.service.PerguntaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/perguntas")
@CrossOrigin("*")
public class PerguntaController {

    private final PerguntaService service;

    public PerguntaController(PerguntaService service) {
        this.service = service;
    }

    @PostMapping
    public Pergunta salvar(@RequestBody Pergunta pergunta) {
        return service.salvar(pergunta);
    }

    @GetMapping
    public List<Pergunta> listar() {
        return service.listarTodas();
    }

    @GetMapping("/nivel/{nivel}")
    public List<Pergunta> buscarPorNivel(@PathVariable Nivel nivel) {
        return service.buscarPorNivel(nivel);
    }
}