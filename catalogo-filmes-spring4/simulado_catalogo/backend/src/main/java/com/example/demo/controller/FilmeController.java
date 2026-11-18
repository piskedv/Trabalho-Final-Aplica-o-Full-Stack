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
import java.util.Optional;

@RestController
@CrossOrigin
public class FilmeController {

    private final FilmeRepository filmeRepository;
    private final GeneroRepository generoRepository;
    private final ProdutoraRepository produtoraRepository;
    private final AvaliacaoRepository avaliacaoRepository;

    public FilmeController(FilmeRepository filmeRepository, GeneroRepository generoRepository,
                           ProdutoraRepository produtoraRepository, AvaliacaoRepository avaliacaoRepository) {
        this.filmeRepository = filmeRepository;
        this.generoRepository = generoRepository;
        this.produtoraRepository = produtoraRepository;
        this.avaliacaoRepository = avaliacaoRepository;
    }

    // Corpo do POST / PUT
    public record FilmeDTO(String titulo, Integer anoLancamento, Integer duracao,
                           String classificacao, Integer generoId, Integer produtoraId) {}

    private ResponseEntity<Map<String, String>> erro(int status, String msg) {
        return ResponseEntity.status(status).body(Map.of("erro", msg));
    }

    // Copia os dados do DTO para o filme; devolve mensagem de erro ou null
    private String preencher(Filme f, FilmeDTO d) {
        if (d.titulo() == null || d.titulo().isBlank()) return "Informe o título.";
        if (d.anoLancamento() == null || d.duracao() == null) return "Informe o ano e a duração.";
        var genero = d.generoId() == null ? null : generoRepository.findById(d.generoId()).orElse(null);
        var produtora = d.produtoraId() == null ? null : produtoraRepository.findById(d.produtoraId()).orElse(null);
        if (genero == null) return "Gênero inexistente.";
        if (produtora == null) return "Produtora inexistente.";
        f.setTitulo(d.titulo().trim());
        f.setAnoLancamento(d.anoLancamento());
        f.setDuracao(d.duracao());
        f.setClassificacao(d.classificacao());
        f.setGenero(genero);
        f.setProdutora(produtora);
        return null;
    }

    // GET /filmes  ->  todos os filmes
    @GetMapping("/filmes")
    public List<Filme> listarTodos() {
        return filmeRepository.findAllByOrderByTitulo();
    }

    // GET /filmes/genero?id=1  ->  filmes de um gênero (busca personalizada)
    @GetMapping("/filmes/genero")
    public List<Filme> buscarPorGenero(@RequestParam Integer id) {
        return filmeRepository.buscarPorGenero(id);
    }

    // POST /filmes  ->  cadastra um filme
    @PostMapping("/filmes")
    public ResponseEntity<?> cadastrar(@RequestBody FilmeDTO dto) {
        Filme filme = new Filme();
        String msg = preencher(filme, dto);
        if (msg != null) return erro(400, msg);
        return ResponseEntity.status(201).body(filmeRepository.save(filme));
    }

    // ---------------- Extras ----------------

    // GET /filmes/titulo?texto=ori  ->  segunda busca personalizada
    @GetMapping("/filmes/titulo")
    public List<Filme> buscarPorTitulo(@RequestParam String texto) {
        return filmeRepository.findByTituloContainingIgnoreCaseOrderByTitulo(texto);
    }

    // PUT /filmes/{id}  ->  edita um filme
    @PutMapping("/filmes/{id}")
    public ResponseEntity<?> editar(@PathVariable Integer id, @RequestBody FilmeDTO dto) {
        Optional<Filme> op = filmeRepository.findById(id);
        if (op.isEmpty()) return erro(404, "Filme com id " + id + " não encontrado.");
        String msg = preencher(op.get(), dto);
        if (msg != null) return erro(400, msg);
        return ResponseEntity.ok(filmeRepository.save(op.get()));
    }

    // DELETE /filmes/{id}  ->  apaga o filme (e as avaliações dele)
    @Transactional
    @DeleteMapping("/filmes/{id}")
    public ResponseEntity<?> apagar(@PathVariable Integer id) {
        if (!filmeRepository.existsById(id)) return erro(404, "Filme com id " + id + " não encontrado.");
        avaliacaoRepository.apagarPorFilme(id);
        filmeRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("mensagem", "Filme removido com sucesso."));
    }
}
