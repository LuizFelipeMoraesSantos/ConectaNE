package com.senac.conectane.controller;

import com.senac.conectane.model.StatusConexao;
import com.senac.conectane.repository.ConexaoRepository;
import com.senac.conectane.repository.MensagemRepository;
import com.senac.conectane.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/resumo")
@RequiredArgsConstructor
public class ResumoController {

    private final UsuarioRepository usuarioRepository;
    private final ConexaoRepository conexaoRepository;
    private final MensagemRepository mensagemRepository;

    @GetMapping("/{usuarioId}")
    public Map<String, Object> obterResumo(@PathVariable Long usuarioId) {
        long totalPerfis = usuarioRepository.count();
        long totalConexoes = conexaoRepository.findBySolicitanteIdOrDestinatarioId(usuarioId, usuarioId).size();
        long pendentes = conexaoRepository.findByDestinatarioIdAndStatus(usuarioId, StatusConexao.PENDENTE).size();
        long naoLidas = mensagemRepository.countByDestinatarioIdAndLidaFalse(usuarioId);

        return Map.of(
            "compatibilidades", Map.of("valor", Math.max(0, totalPerfis - 1), "detalhe", "perfis no ecossistema"),
            "conexoes", Map.of("valor", totalConexoes, "detalhe", pendentes + " pendentes"),
            "mensagens", Map.of("valor", naoLidas, "detalhe", "não lidas"),
            "visualizacoes", Map.of("valor", 12, "detalhe", "este mês"),
            "notificacoes", pendentes
        );
    }
}