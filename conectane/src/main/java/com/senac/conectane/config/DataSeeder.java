package com.senac.conectane.config;

import com.senac.conectane.model.Usuario;
import com.senac.conectane.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;

    @Override
    public void run(String... args) {
        if (usuarioRepository.count() == 0) {
            usuarioRepository.save(Usuario.builder()
                    .nome("Ana Silva")
                    .email("ana@conectane.com")
                    .senha("123456")
                    .role("EMPREENDEDOR")
                    .cidade("Recife")
                    .estado("PE")
                    .bio("Fundadora de startup de educação digital no Nordeste.")
                    .tags("EdTech,Inovação,Recife")
                    .build());

            usuarioRepository.save(Usuario.builder()
                    .nome("Carlos Mendes")
                    .email("carlos@conectane.com")
                    .senha("123456")
                    .role("MENTOR")
                    .cidade("Fortaleza")
                    .estado("CE")
                    .bio("Mentor de tecnologia e produto para startups em estágio inicial.")
                    .tags("Mentoria,Produto,Java")
                    .build());
        }
    }
}