package com.example.demo.controller;

import com.example.demo.model.Genero;
import com.example.demo.model.Produtora;
import com.example.demo.model.Usuario;
import com.example.demo.repository.GeneroRepository;
import com.example.demo.repository.ProdutoraRepository;
import com.example.demo.repository.UsuarioRepository;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Listas usadas para preencher os selects do front-end
@RestController
@CrossOrigin
public class ApoioController {

    private final GeneroRepository generoRepository;
    private final ProdutoraRepository produtoraRepository;
    private final UsuarioRepository usuarioRepository;

    public ApoioController(GeneroRepository g, ProdutoraRepository p, UsuarioRepository u) {
        this.generoRepository = g;
        this.produtoraRepository = p;
        this.usuarioRepository = u;
    }

    @GetMapping("/generos")    public List<Genero> generos()       { return generoRepository.findAll(); }
    @GetMapping("/produtoras") public List<Produtora> produtoras() { return produtoraRepository.findAll(); }
    @GetMapping("/usuarios")   public List<Usuario> usuarios()     { return usuarioRepository.findAll(); }
}
