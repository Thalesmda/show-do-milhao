package com.thales.showdomilhao.controller;

/**
 * @author Thales Monteiro
 * @since 2026
 */
import com.thales.showdomilhao.dto.RespostaDTO;
import com.thales.showdomilhao.entity.Jogo;
import com.thales.showdomilhao.service.JogoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/jogo")
@CrossOrigin
public class JogoController {

    private final JogoService jogoService;

    public JogoController(JogoService jogoService) {
        this.jogoService = jogoService;
    }

    // 🎮 Iniciar jogo
    @PostMapping("/iniciar")
    public Jogo iniciar(@RequestParam String nome) {
        return jogoService.iniciarJogo(nome);
    }

    // 🧠 Responder pergunta
    @PostMapping("/{id}/responder")
    public RespostaDTO responder(
            @PathVariable Long id,
            @RequestParam String resposta) {

        return jogoService.responder(id, resposta);
    }

    // 📊 Buscar estado atual
    @GetMapping("/{id}")
    public Jogo buscar(@PathVariable Long id) {
        return jogoService.buscarPorId(id);
    }
}
