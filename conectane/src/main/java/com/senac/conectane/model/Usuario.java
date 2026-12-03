package com.senac.conectane.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;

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

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(nullable = false)
    private String senha;

    @Column(nullable = false)
    private String role; // STARTUP, INVESTIDOR ou MENTOR

    private String nomeEntidade;
    private String subtitulo;
    private String cidade;
    private String estado;

    @Column(length = 1000)
    private String descricao;

    @Column(length = 500)
    private String foto;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "usuario_setores", joinColumns = @JoinColumn(name = "usuario_id"))
    @Column(name = "setor")
    @Builder.Default
    private List<String> setores = new ArrayList<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "usuario_estagios", joinColumns = @JoinColumn(name = "usuario_id"))
    @Column(name = "estagio")
    @Builder.Default
    private List<String> estagios = new ArrayList<>();

    // STARTUP
    private BigDecimal valorBuscado;
    private String site;

    // INVESTIDOR
    private BigDecimal ticketMin;
    private BigDecimal ticketMax;

    // MENTOR
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "usuario_especialidades", joinColumns = @JoinColumn(name = "usuario_id"))
    @Column(name = "especialidade")
    @Builder.Default
    private List<String> especialidades = new ArrayList<>();

    private String disponibilidade;

    @Builder.Default
    private Integer percentualPerfil = 0;

    @Builder.Default
    private LocalDateTime criadoEm = LocalDateTime.now();
}