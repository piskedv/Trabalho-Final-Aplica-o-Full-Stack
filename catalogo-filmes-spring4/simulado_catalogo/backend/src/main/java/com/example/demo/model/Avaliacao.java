package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "avaliacao")
public class Avaliacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_avaliacao")
    private Integer id;

    @Column(name = "critica_avaliacao", columnDefinition = "TEXT")
    private String critica;

    @Column(name = "nota_avaliacao")
    private Double nota;

    // Muitas avaliações para um filme
    @ManyToOne
    @JoinColumn(name = "id_filme", nullable = false)
    private Filme filme;

    // Muitas avaliações para um usuário
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    public Integer getId() { return id; }
    public String getCritica() { return critica; }
    public Double getNota() { return nota; }
    public Filme getFilme() { return filme; }
    public Usuario getUsuario() { return usuario; }

    public void setCritica(String critica) { this.critica = critica; }
    public void setNota(Double nota) { this.nota = nota; }
    public void setFilme(Filme filme) { this.filme = filme; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
}
