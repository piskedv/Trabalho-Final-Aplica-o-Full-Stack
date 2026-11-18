package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "produtora")
public class Produtora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_produtora")
    private Integer id;

    @Column(name = "nome_produtora")
    private String nomeProdutora;

    @Column(name = "pais_produtora")
    private String paisProdutora;

    public Integer getId() { return id; }
    public String getNomeProdutora() { return nomeProdutora; }
    public String getPaisProdutora() { return paisProdutora; }
}
