package com.example.demo.repository;

import com.example.demo.model.Avaliacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Integer> {

    @Query("SELECT a FROM Avaliacao a WHERE a.filme.id = :filmeId ORDER BY a.id DESC")
    List<Avaliacao> buscarPorFilme(@Param("filmeId") Integer filmeId);

    @Modifying
    @Query("DELETE FROM Avaliacao a WHERE a.filme.id = :filmeId")
    void apagarPorFilme(@Param("filmeId") Integer filmeId);
}
