package com.senac.conectane.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "conexoes")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Conexao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "solicitante_id")
    private Usuario solicitante;

    @ManyToOne(optional = false)
    @JoinColumn(name = "destinatario_id")
    private Usuario destinatario;

    @Column(length = 500)
    private String mensagem;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private StatusConexao status = StatusConexao.PENDENTE;

    @Builder.Default
    private LocalDateTime criadoEm = LocalDateTime.now();
}