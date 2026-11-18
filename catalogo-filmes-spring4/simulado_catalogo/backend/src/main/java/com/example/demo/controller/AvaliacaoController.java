package com.example.demo.controller;

import com.example.demo.model.Avaliacao;
import com.example.demo.repository.AvaliacaoRepository;
import com.example.demo.repository.FilmeRepository;
import com.example.demo.repository.UsuarioRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
public class AvaliacaoController {

    private final AvaliacaoRepository avaliacaoRepository;
    private final FilmeRepository filmeRepository;
    private final UsuarioRepository usuarioRepository;

    public AvaliacaoController(AvaliacaoRepository avaliacaoRepository, FilmeRepository filmeRepository,
                               UsuarioRepository usuarioRepository) {
        this.avaliacaoRepository = avaliacaoRepository;
        this.filmeRepository = filmeRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public record AvaliacaoDTO(Integer filmeId, Integer usuarioId, Double nota, String critica) {}

    // GET /avaliacoes            -> todas
    // GET /avaliacoes?filmeId=1  -> avaliações de um filme
    @GetMapping("/avaliacoes")
    public List<Avaliacao> listar(@RequestParam(required = false) Integer filmeId) {
        return filmeId == null ? avaliacaoRepository.findAll() : avaliacaoRepository.buscarPorFilme(filmeId);
    }

    // POST /avaliacoes  ->  cadastra uma avaliação
    @PostMapping("/avaliacoes")
    public ResponseEntity<?> cadastrar(@RequestBody AvaliacaoDTO dto) {
        var filme = dto.filmeId() == null ? null : filmeRepository.findById(dto.filmeId()).orElse(null);
        var usuario = dto.usuarioId() == null ? null : usuarioRepository.findById(dto.usuarioId()).orElse(null);
        if (filme == null) return ResponseEntity.status(404).body(Map.of("erro", "Filme não encontrado."));
        if (usuario == null) return ResponseEntity.status(404).body(Map.of("erro", "Usuário não encontrado."));
        if (dto.nota() == null || dto.nota() < 0 || dto.nota() > 10)
            return ResponseEntity.badRequest().body(Map.of("erro", "A nota deve estar entre 0 e 10."));

        Avaliacao a = new Avaliacao();
        a.setFilme(filme);
        a.setUsuario(usuario);
        a.setNota(dto.nota());
        a.setCritica(dto.critica());
        return ResponseEntity.status(201).body(avaliacaoRepository.save(a));
    }
}
