package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer id;

    @Column(name = "nome_usuario")
    private String nomeUsuario;

    @Column(name = "telefone_usuario")
    private String telefoneUsuario;

    public Integer getId() { return id; }
    public String getNomeUsuario() { return nomeUsuario; }
    public String getTelefoneUsuario() { return telefoneUsuario; }
}
