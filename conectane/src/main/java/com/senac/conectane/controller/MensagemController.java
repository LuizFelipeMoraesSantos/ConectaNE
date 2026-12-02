package com.senac.conectane.controller;

import com.senac.conectane.model.Mensagem;
import com.senac.conectane.repository.MensagemRepository;
import com.senac.conectane.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mensagens")
@RequiredArgsConstructor
public class MensagemController {

    private final MensagemRepository mensagemRepository;
    private final UsuarioRepository usuarioRepository;

    @GetMapping("/conversa")
    public List<Mensagem> buscarConversa(@RequestParam Long usuario1, @RequestParam Long usuario2) {
        return mensagemRepository.buscarConversa(usuario1, usuario2);
    }

    @PostMapping
    public ResponseEntity<Mensagem> enviar(@RequestBody Map<String, Object> body) {
        Long remetenteId = Long.valueOf(body.get("remetenteId").toString());
        Long destinatarioId = Long.valueOf(body.get("destinatarioId").toString());
        String texto = body.get("texto").toString();

        Mensagem msg = Mensagem.builder()
                .remetente(usuarioRepository.findById(remetenteId).orElseThrow())
                .destinatario(usuarioRepository.findById(destinatarioId).orElseThrow())
                .texto(texto)
                .build();

        return ResponseEntity.ok(mensagemRepository.save(msg));
    }

    @PatchMapping("/{id}/lida")
    public ResponseEntity<Mensagem> marcarComoLida(@PathVariable Long id) {
        return mensagemRepository.findById(id).map(m -> {
            m.setLida(true);
            return ResponseEntity.ok(mensagemRepository.save(m));
        }).orElse(ResponseEntity.notFound().build());
    }
}