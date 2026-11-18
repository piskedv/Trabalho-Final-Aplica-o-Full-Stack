package com.example.demo.repository;

import com.example.demo.model.Filme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FilmeRepository extends JpaRepository<Filme, Integer> {

    // Lista os filmes com gênero e produtora.
    @Query("SELECT f FROM Filme f JOIN FETCH f.genero JOIN FETCH f.produtora ORDER BY f.titulo")
    List<Filme> listarTodos();

    // Busca filmes pelo gênero.
    @Query("SELECT f FROM Filme f JOIN FETCH f.genero JOIN FETCH f.produtora WHERE f.genero.id = :id ORDER BY f.titulo")
    List<Filme> buscarPorGenero(@Param("id") Integer id);

    // Busca parte do título, sem diferenciar maiúsculas e minúsculas.
    @Query("SELECT f FROM Filme f JOIN FETCH f.genero JOIN FETCH f.produtora WHERE LOWER(f.titulo) LIKE LOWER(CONCAT('%', :texto, '%')) ORDER BY f.titulo")
    List<Filme> buscarPorTitulo(@Param("texto") String texto);
}
