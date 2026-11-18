package com.example.demo.repository;

import com.example.demo.model.Avaliacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Integer> {

    // Lista todas as avaliações trazendo filme e usuário.
    @Query("SELECT a FROM Avaliacao a JOIN FETCH a.filme f JOIN FETCH f.genero JOIN FETCH f.produtora JOIN FETCH a.usuario ORDER BY a.id DESC")
    List<Avaliacao> listarTodas();

    // Busca as avaliações de um filme.
    @Query("SELECT a FROM Avaliacao a JOIN FETCH a.filme f JOIN FETCH f.genero JOIN FETCH f.produtora JOIN FETCH a.usuario WHERE f.id = :filmeId ORDER BY a.id DESC")
    List<Avaliacao> buscarPorFilme(@Param("filmeId") Integer filmeId);

    // Apaga as avaliações antes de excluir o filme.
    @Modifying
    @Query("DELETE FROM Avaliacao a WHERE a.filme.id = :filmeId")
    void apagarPorFilme(@Param("filmeId") Integer filmeId);
}
