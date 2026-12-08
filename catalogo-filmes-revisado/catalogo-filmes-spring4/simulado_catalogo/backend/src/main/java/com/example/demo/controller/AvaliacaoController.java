package com.example.demo.controller;

import com.example.demo.model.Avaliacao;
import com.example.demo.repository.AvaliacaoRepository;
import com.example.demo.repository.FilmeRepository;
import com.example.demo.repository.UsuarioRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class AvaliacaoController {

    private final AvaliacaoRepository avaliacaoRepository;
    private final FilmeRepository filmeRepository;
    private final UsuarioRepository usuarioRepository;

    public AvaliacaoController(AvaliacaoRepository avaliacaoRepository,
                               FilmeRepository filmeRepository,
                               UsuarioRepository usuarioRepository) {
        this.avaliacaoRepository = avaliacaoRepository;
        this.filmeRepository = filmeRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // GET /avaliacoes: lista todas as avaliações ou as de um filme específico.
    @GetMapping("/avaliacoes")
    public ResponseEntity<List<Avaliacao>> listar(@RequestParam(required = false) Integer filmeId) {
        if (filmeId == null) {
            return ResponseEntity.ok(avaliacaoRepository.listarTodas());
        }

        return ResponseEntity.ok(avaliacaoRepository.buscarPorFilme(filmeId));
    }

    //POST /filmes: Crítica
    @PostMapping("/avaliacoes")
   
    public ResponseEntity<?> cadastrar(@RequestBody Avaliacao avaliacao) {

    if (avaliacao.getFilme() == null) {
        return ResponseEntity.badRequest().body("Informe o filme.");
    }

    var filme = filmeRepository.findById(avaliacao.getFilme().getId()).orElse(null);

    if (filme == null) {
        return ResponseEntity.badRequest().body("Filme não encontrado.");
    }

    avaliacao.setFilme(filme);

    // O usuário é opcional
    if (avaliacao.getUsuario() != null) {

        var usuario = usuarioRepository.findById(avaliacao.getUsuario().getId()).orElse(null);

        if (usuario == null) {
            return ResponseEntity.badRequest().body("Usuário não encontrado.");
        }

        avaliacao.setUsuario(usuario);
    }

    return ResponseEntity.ok(avaliacaoRepository.save(avaliacao));
}

  
}

