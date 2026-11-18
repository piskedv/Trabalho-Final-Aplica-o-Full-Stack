package com.example.demo.controller;

import com.example.demo.model.Filme;
import com.example.demo.repository.AvaliacaoRepository;
import com.example.demo.repository.FilmeRepository;
import com.example.demo.repository.GeneroRepository;
import com.example.demo.repository.ProdutoraRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
public class FilmeController {

    private final FilmeRepository filmeRepository;
    private final GeneroRepository generoRepository;
    private final ProdutoraRepository produtoraRepository;
    private final AvaliacaoRepository avaliacaoRepository;

    public FilmeController(FilmeRepository filmeRepository,
                           GeneroRepository generoRepository,
                           ProdutoraRepository produtoraRepository,
                           AvaliacaoRepository avaliacaoRepository) {
        this.filmeRepository = filmeRepository;
        this.generoRepository = generoRepository;
        this.produtoraRepository = produtoraRepository;
        this.avaliacaoRepository = avaliacaoRepository;
    }

    // GET /filmes -> lista todos os filmes.
    @GetMapping("/filmes")
    public ResponseEntity<List<Filme>> listarTodos() {
        return ResponseEntity.ok(filmeRepository.listarTodos());
    }

    // GET /filmes/genero?id=1 -> busca filmes pelo gênero.
    @GetMapping("/filmes/genero")
    public ResponseEntity<List<Filme>> buscarPorGenero(@RequestParam Integer id) {
        return ResponseEntity.ok(filmeRepository.buscarPorGenero(id));
    }

    // GET /filmes/titulo?texto=ori -> busca parte do título.
    @GetMapping("/filmes/titulo")
    public ResponseEntity<List<Filme>> buscarPorTitulo(@RequestParam String texto) {
        return ResponseEntity.ok(filmeRepository.buscarPorTitulo(texto));
    }

    // POST /filmes -> cadastra um filme.
    // O JSON recebe gênero e produtora com seus IDs.
    @PostMapping("/filmes")
    public ResponseEntity<?> cadastrar(@RequestBody Filme filme) {
        if (filme.getGenero() == null || filme.getProdutora() == null) {
            return ResponseEntity.badRequest().body("Informe o gênero e a produtora.");
        }

        var genero = generoRepository.findById(filme.getGenero().getId()).orElse(null);
        var produtora = produtoraRepository.findById(filme.getProdutora().getId()).orElse(null);

        if (genero == null || produtora == null) {
            return ResponseEntity.badRequest().body("Gênero ou produtora não encontrados.");
        }

        filme.setGenero(genero);
        filme.setProdutora(produtora);

        return ResponseEntity.ok(filmeRepository.save(filme));
    }

    // PUT /filmes/{id} -> altera um filme.
    @PutMapping("/filmes/{id}")
    public ResponseEntity<?> editar(@PathVariable Integer id, @RequestBody Filme dados) {
        Filme filme = filmeRepository.findById(id).orElse(null);

        if (filme == null) {
            return ResponseEntity.notFound().build();
        }

        if (dados.getGenero() == null || dados.getProdutora() == null) {
            return ResponseEntity.badRequest().body("Informe o gênero e a produtora.");
        }

        var genero = generoRepository.findById(dados.getGenero().getId()).orElse(null);
        var produtora = produtoraRepository.findById(dados.getProdutora().getId()).orElse(null);

        if (genero == null || produtora == null) {
            return ResponseEntity.badRequest().body("Gênero ou produtora não encontrados.");
        }

        filme.setTitulo(dados.getTitulo());
        filme.setAnoLancamento(dados.getAnoLancamento());
        filme.setDuracao(dados.getDuracao());
        filme.setClassificacao(dados.getClassificacao());
        filme.setGenero(genero);
        filme.setProdutora(produtora);

        return ResponseEntity.ok(filmeRepository.save(filme));
    }

    // DELETE /filmes/{id} -> apaga o filme e suas avaliações.
    @Transactional
    @DeleteMapping("/filmes/{id}")
    public ResponseEntity<?> apagar(@PathVariable Integer id) {
        if (!filmeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        avaliacaoRepository.apagarPorFilme(id);
        filmeRepository.deleteById(id);

        return ResponseEntity.ok(Map.of("mensagem", "Filme removido com sucesso."));
    }
}
