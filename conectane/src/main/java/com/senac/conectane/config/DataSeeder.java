package com.senac.conectane.config;

import com.senac.conectane.model.Usuario;
import com.senac.conectane.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        for (Usuario usuario : usuarioRepository.findAll()) {
            String senha = usuario.getSenha();

            if (senha != null &&
                !senha.matches("\\$2[aby]\\$\\d{2}\\$[./A-Za-z0-9]{53}")) {

                usuario.setSenha(passwordEncoder.encode(senha));
                usuarioRepository.save(usuario);
            }
        }

        if (usuarioRepository.count() == 0) {
            usuarioRepository.save(Usuario.builder()
                    .nome("Marina Lima")
                    .email("marina@invest.com")
                    .senha(passwordEncoder.encode("12345678"))
                    .role("INVESTIDOR")
                    .nomeEntidade("Maré Capital")
                    .subtitulo("Marina Lima, sócia")
                    .cidade("Recife")
                    .estado("PE")
                    .descricao("Invisto em negócios de impacto no Nordeste, com foco em crédito e inclusão financeira.")
                    .foto("https://images.unsplash.com/photo-1573496359142-b8d87734a5a2?w=150")
                    .setores(List.of("Fintech", "AgTech"))
                    .estagios(List.of("Pré-seed", "Seed"))
                    .ticketMin(new BigDecimal("300000"))
                    .ticketMax(new BigDecimal("2000000"))
                    .percentualPerfil(80)
                    .build());

            usuarioRepository.save(Usuario.builder()
                    .nome("Ana Beatriz")
                    .email("ana@sertaobio.com")
                    .senha(passwordEncoder.encode("12345678"))
                    .role("STARTUP")
                    .nomeEntidade("Sertão Bio")
                    .subtitulo("Ana Beatriz, fundadora")
                    .cidade("Recife")
                    .estado("PE")
                    .descricao("Insumos biológicos para a agricultura semiárida, reduzindo em 32% o custo de fertilização.")
                    .foto("https://images.unsplash.com/photo-1580489944761-15a19d654956?w=150")
                    .setores(List.of("AgTech"))
                    .estagios(List.of("Série A"))
                    .valorBuscado(new BigDecimal("5000000"))
                    .site("https://sertaobio.example")
                    .percentualPerfil(95)
                    .build());

            usuarioRepository.save(Usuario.builder()
                    .nome("Paula Siqueira")
                    .email("paula@mentoria.com")
                    .senha(passwordEncoder.encode("12345678"))
                    .role("MENTOR")
                    .nomeEntidade("Paula Siqueira")
                    .subtitulo("Mentora, ex-CFO de scale-up")
                    .cidade("Recife")
                    .estado("PE")
                    .descricao("Ajuda fundadores a preparar a primeira rodada, desde o modelo financeiro até a conversa com investidores.")
                    .setores(List.of("Fintech", "Logística"))
                    .estagios(List.of("Pré-seed", "Seed"))
                    .especialidades(List.of("Captação de investimento", "Finanças", "Valuation"))
                    .disponibilidade("Até 4 horas por mês")
                    .percentualPerfil(90)
                    .build());
        }
    }
}
