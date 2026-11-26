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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_filme", nullable = false)
    private Filme filme;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = true)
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


//nullable = false significa que o banco de dados exige um usuário associado a cada avaliação.