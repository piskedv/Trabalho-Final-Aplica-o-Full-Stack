package com.example.demo.controller;

import com.example.demo.model.Genero;
import com.example.demo.model.Produtora;
import com.example.demo.model.Usuario;
import com.example.demo.repository.GeneroRepository;
import com.example.demo.repository.ProdutoraRepository;
import com.example.demo.repository.UsuarioRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class ApoioController {

    private final GeneroRepository generoRepository;
    private final ProdutoraRepository produtoraRepository;
    private final UsuarioRepository usuarioRepository;

    public ApoioController(GeneroRepository generoRepository,
                           ProdutoraRepository produtoraRepository,
                           UsuarioRepository usuarioRepository) {
        this.generoRepository = generoRepository;
        this.produtoraRepository = produtoraRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // GET /generos -> lista os gêneros.
    @GetMapping("/generos")
    public List<Genero> listarGeneros() {
        return generoRepository.findAll();
    }

    // GET /produtoras -> lista as produtoras.
    @GetMapping("/produtoras")
    public List<Produtora> listarProdutoras() {
        return produtoraRepository.findAll();
    }

    // GET /usuarios -> lista os usuários.
    @GetMapping("/usuarios")
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }
}
