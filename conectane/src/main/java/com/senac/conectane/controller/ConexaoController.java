package com.senac.conectane.controller;

import com.senac.conectane.model.*;
import com.senac.conectane.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/conexoes")
@RequiredArgsConstructor
public class ConexaoController {

    private final ConexaoRepository conexaoRepository;
    private final UsuarioRepository usuarioRepository;

    @GetMapping("/usuario/{usuarioId}")
    public List<Conexao> listarDoUsuario(@PathVariable Long usuarioId) {
        return conexaoRepository.findBySolicitanteIdOrDestinatarioId(usuarioId, usuarioId);
    }

    @PostMapping
    public ResponseEntity<Conexao> solicitar(@RequestBody Map<String, Long> body) {
        Usuario solicitante = usuarioRepository.findById(body.get("solicitanteId")).orElseThrow();
        Usuario destinatario = usuarioRepository.findById(body.get("destinatarioId")).orElseThrow();

        Conexao conexao = Conexao.builder()
                .solicitante(solicitante)
                .destinatario(destinatario)
                .status(StatusConexao.PENDENTE)
                .build();

        return ResponseEntity.ok(conexaoRepository.save(conexao));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Conexao> atualizarStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return conexaoRepository.findById(id).map(c -> {
            c.setStatus(StatusConexao.valueOf(body.get("status").toUpperCase()));
            return ResponseEntity.ok(conexaoRepository.save(c));
        }).orElse(ResponseEntity.notFound().build());
    }
}