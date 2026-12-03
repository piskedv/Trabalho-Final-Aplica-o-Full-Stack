package com.example.demo.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;

import com.example.demo.repository.GeneroRepository;
import com.example.demo.repository.ProdutoraRepository;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.model.Usuario;
import com.example.demo.model.Genero;
import com.example.demo.model.Produtora;
import java.util.List;

@RestController 
@CrossOrigin 
public class ApoioController {
    
    private final GeneroRepository generoRepository;
    private final ProdutoraRepository produtoraRepository;
    private final UsuarioRepository usuarioRepository;

    public ApoioController(GeneroRepository generoRepository, ProdutoraRepository produtoraRepository, UsuarioRepository usuarioRepository) {
        this.generoRepository = generoRepository;
        this.produtoraRepository = produtoraRepository;
        this.usuarioRepository = usuarioRepository;
    }
 
    @GetMapping("/apoio/generos")
    public ResponseEntity<List<Genero>> listarGeneros() {
        return ResponseEntity.ok(generoRepository.findAll());
    }

    @GetMapping("/apoio/produtoras")
    public ResponseEntity<List<Produtora>> listarProdutoras() {
        return ResponseEntity.ok(produtoraRepository.findAll());
    }

    @GetMapping("/apoio/usuarios")
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        return ResponseEntity.ok(usuarioRepository.findAll());
    }
 
    
}


