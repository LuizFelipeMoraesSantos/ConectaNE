package com.senac.conectane.controller;

import com.senac.conectane.model.Usuario;
import com.senac.conectane.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/perfis")
@RequiredArgsConstructor
public class PerfilController {

    private final UsuarioRepository usuarioRepository;

    @GetMapping
    public List<Usuario> listarTodos(@RequestParam(required = false) String role) {
        if (role != null && !role.isBlank()) {
            return usuarioRepository.findByRoleIgnoreCase(role);
        }
        return usuarioRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarPorId(@PathVariable Long id) {
        return usuarioRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usuario> atualizar(@PathVariable Long id, @RequestBody Usuario dados) {
        return usuarioRepository.findById(id).map(u -> {
            if (dados.getNome() != null) u.setNome(dados.getNome());
            u.setNomeEntidade(dados.getNomeEntidade());
            u.setSubtitulo(dados.getSubtitulo());
            u.setCidade(dados.getCidade());
            u.setEstado(dados.getEstado());
            u.setDescricao(dados.getDescricao());
            u.setFoto(dados.getFoto());
            if (dados.getSetores() != null) u.setSetores(dados.getSetores());
            if (dados.getEstagios() != null) u.setEstagios(dados.getEstagios());
            u.setValorBuscado(dados.getValorBuscado());
            u.setSite(dados.getSite());
            u.setTicketMin(dados.getTicketMin());
            u.setTicketMax(dados.getTicketMax());
            if (dados.getEspecialidades() != null) u.setEspecialidades(dados.getEspecialidades());
            u.setDisponibilidade(dados.getDisponibilidade());
            if (dados.getPercentualPerfil() != null) u.setPercentualPerfil(dados.getPercentualPerfil());
            return ResponseEntity.ok(usuarioRepository.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }
}