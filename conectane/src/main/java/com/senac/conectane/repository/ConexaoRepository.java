package com.senac.conectane.repository;

import com.senac.conectane.model.Conexao;
import com.senac.conectane.model.StatusConexao;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConexaoRepository extends JpaRepository<Conexao, Long> {
    List<Conexao> findBySolicitanteIdOrDestinatarioId(Long solicitanteId, Long destinatarioId);
    List<Conexao> findByDestinatarioIdAndStatus(Long destinatarioId, StatusConexao status);
}