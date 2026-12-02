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
            u.setNome(dados.getNome());
            u.setBio(dados.getBio());
            u.setCidade(dados.getCidade());
            u.setEstado(dados.getEstado());
            u.setTags(dados.getTags());
            u.setFotoUrl(dados.getFotoUrl());
            return ResponseEntity.ok(usuarioRepository.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }
}