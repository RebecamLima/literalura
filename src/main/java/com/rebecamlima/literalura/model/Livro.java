package com.rebecamlima.literalura.model;

import jakarta.persistence.*;

@Entity
@Table(name = "livros")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String titulo;
    private String idioma;
    private Double numeroDownloads;

    @ManyToOne(cascade = CascadeType.MERGE)
    private Autor autor;

    // Construtor padrão exigido pela JPA
    public Livro() {}

    // Construtor que converte o Record DadosLivro para a Entidade do Banco
    public Livro(DadosLivro dadosLivro) {
        this.titulo = dadosLivro.titulo();
        this.idioma = dadosLivro.idiomas() != null && !dadosLivro.idiomas().isEmpty()
                ? dadosLivro.idiomas().get(0)
                : "Desconhecido";
        this.numeroDownloads = dadosLivro.numeroDownloads() != null ? dadosLivro.numeroDownloads() : 0.0;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }

    public Double getNumeroDownloads() { return numeroDownloads; }
    public void setNumeroDownloads(Double numeroDownloads) { this.numeroDownloads = numeroDownloads; }

    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }

    @Override
    public String toString() {
        String nomeAutor = (autor != null) ? autor.getNome() : "Desconhecido";
        return String.format("""
           ----------------- LIVRO -----------------
           Título: %s
           Autor: %s
           Idioma: %s
           Número de downloads: %.1f
           -----------------------------------------""",
                titulo, nomeAutor, idioma, numeroDownloads);
    }
}