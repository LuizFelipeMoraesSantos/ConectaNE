package com.senac.conectane.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mensagens")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Mensagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "remetente_id")
    private Usuario remetente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "destinatario_id")
    private Usuario destinatario;

    @Column(nullable = false, length = 2000)
    private String conteudo;

    @Builder.Default
    private boolean lida = false;

    @Builder.Default
    private LocalDateTime enviadaEm = LocalDateTime.now();
}