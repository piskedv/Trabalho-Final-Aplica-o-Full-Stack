package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "filme")
public class Filme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_filme")
    private Integer id;

    @Column(name = "titulo")
    private String titulo;

    @Column(name = "ano_lancamento")
    private Integer anoLancamento;

    @Column(name = "duracao")
    private Integer duracao;

    @Column(name = "classificacao")
    private String classificacao;

    // Muitos filmes para um gênero
    @ManyToOne
    @JoinColumn(name = "id_genero")
    private Genero genero;

    // Muitos filmes para uma produtora
    @ManyToOne
    @JoinColumn(name = "id_produtora")
    private Produtora produtora;

    public Integer getId() { return id; }
    public String getTitulo() { return titulo; }
    public Integer getAnoLancamento() { return anoLancamento; }
    public Integer getDuracao() { return duracao; }
    public String getClassificacao() { return classificacao; }
    public Genero getGenero() { return genero; }
    public Produtora getProdutora() { return produtora; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setAnoLancamento(Integer anoLancamento) { this.anoLancamento = anoLancamento; }
    public void setDuracao(Integer duracao) { this.duracao = duracao; }
    public void setClassificacao(String classificacao) { this.classificacao = classificacao; }
    public void setGenero(Genero genero) { this.genero = genero; }
    public void setProdutora(Produtora produtora) { this.produtora = produtora; }
}
