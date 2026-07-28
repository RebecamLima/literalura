package com.rebecamlima.literalura.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "autores")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String nome;
    private Integer anoNascimento;
    private Integer anoFalecimento;

    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Livro> livros = new ArrayList<>();

    // Construtor padrão exigido pela JPA
    public Autor() {}

    // Construtor que recebe o Record do Jackson
    public Autor(DadosAutor dadosAutor) {
        this.nome = dadosAutor.nome();
        this.anoNascimento = dadosAutor.anoNascimento();
        this.anoFalecimento = dadosAutor.anoFalecimento();
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Integer getAnoNascimento() { return anoNascimento; }
    public void setAnoNascimento(Integer anoNascimento) { this.anoNascimento = anoNascimento; }

    public Integer getAnoFalecimento() { return anoFalecimento; }
    public void setAnoFalecimento(Integer anoFalecimento) { this.anoFalecimento = anoFalecimento; }

    public List<Livro> getLivros() { return livros; }
    public void setLivros(List<Livro> livros) { this.livros = livros; }

    @Override
    public String toString() {
        String nascimento = (anoNascimento != null) ? anoNascimento.toString() : "N/A";
        String falecimento = (anoFalecimento != null) ? anoFalecimento.toString() : "N/A";

        // Pega os títulos dos livros associados a este autor
        String titulosLivros = (livros != null && !livros.isEmpty())
                ? livros.stream().map(Livro::getTitulo).reduce((a, b) -> a + ", " + b).orElse("")
                : "Nenhum livro registrado";

        return String.format("""
           Autor: %s
           Ano de nascimento: %s
           Ano de falecimento: %s
           Livros: [%s]
           -----------------------------------------""",
                nome, nascimento, falecimento, titulosLivros);
    }
}