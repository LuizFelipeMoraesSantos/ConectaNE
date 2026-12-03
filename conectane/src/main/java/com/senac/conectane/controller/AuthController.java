
package com.senac.conectane.controller;

import com.senac.conectane.model.Usuario;
import com.senac.conectane.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

        private final UsuarioRepository usuarioRepository;
        private final PasswordEncoder passwordEncoder;

        @PostMapping("/register")
        public ResponseEntity<?> register(
                        @RequestBody Usuario novoUsuario) {

                String senha = novoUsuario.getSenha();

                if (senha == null || senha.length() < 8
                                || senha.getBytes(StandardCharsets.UTF_8).length > 72) {
                        return ResponseEntity.badRequest()
                                        .body(Map.of("erro",
                                                        "Senha deve ter no mínimo 8 caracteres e no máximo 72 bytes"));
                }

                if (novoUsuario.getEmail() == null
                                || novoUsuario.getEmail().isBlank()) {
                        return ResponseEntity.badRequest()
                                        .body(Map.of("erro", "Informe o e-mail"));
                }

                if (usuarioRepository.findByEmail(
                                novoUsuario.getEmail()).isPresent()) {

                        return ResponseEntity.status(HttpStatus.CONFLICT)
                                        .body(Map.of("erro", "E-mail já cadastrado"));
                }

                novoUsuario.setId(null);
                novoUsuario.setSenha(
                                passwordEncoder.encode(senha));

                return ResponseEntity.status(HttpStatus.CREATED)
                                .body(usuarioRepository.save(novoUsuario));
        }

        @PostMapping("/login")
        public ResponseEntity<?> login(
                        @RequestBody Map<String, String> credenciais) {

                String email = credenciais.get("email");
                String senha = credenciais.get("senha");

                if (email == null || senha == null
                                || senha.getBytes(StandardCharsets.UTF_8).length > 72) {
                        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                        .body(Map.of("erro",
                                                        "E-mail ou senha inválidos"));
                }

                return usuarioRepository.findByEmail(email)
                                .filter(u -> passwordEncoder.matches(
                                                senha, u.getSenha()))
                                .<ResponseEntity<?>>map(ResponseEntity::ok)
                                .orElseGet(() -> ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                                .body(Map.of("erro",
                                                                "E-mail ou senha inválidos")));
        }
}
