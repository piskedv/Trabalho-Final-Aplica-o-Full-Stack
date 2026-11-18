package com.example.demo.repository;

import com.example.demo.model.Filme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FilmeRepository extends JpaRepository<Filme, Integer> {

    List<Filme> findAllByOrderByTitulo();

    // Busca personalizada: filmes de um gênero
    @Query("SELECT f FROM Filme f WHERE f.genero.id = :generoId ORDER BY f.titulo")
    List<Filme> buscarPorGenero(@Param("generoId") Integer generoId);

    // Extra: segunda busca personalizada (parte do título)
    List<Filme> findByTituloContainingIgnoreCaseOrderByTitulo(String titulo);
}
