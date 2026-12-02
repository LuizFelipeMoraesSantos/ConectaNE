package com.senac.conectane.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String senha;

    @Column(nullable = false)
    private String role; // Ex: "EMPREENDEDOR", "MENTOR", "INVESTIDOR"

    private String cidade;
    private String estado;

    @Column(length = 1000)
    private String bio;

    private String tags; // Separadas por vírgula. Ex: "Java,Inovação,Recife"
    private String fotoUrl;

    @Builder.Default
    private LocalDateTime criadoEm = LocalDateTime.now();
}