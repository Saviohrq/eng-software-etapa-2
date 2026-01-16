package com.biblioteca.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa um autor de livros
 */
public class Autor {
    private int id;
    private String nome;
    private String nacionalidade;
    private String biografia;
    private List<Livro> livros;

    public Autor() {
        this.livros = new ArrayList<>();
    }

    public Autor(int id, String nome, String nacionalidade, String biografia) {
        this.id = id;
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.biografia = biografia;
        this.livros = new ArrayList<>();
    }

    /**
     * Consulta todas as obras escritas pelo autor
     * 
     * @return Lista de livros do autor
     */
    public List<Livro> consultarObras() {
        return new ArrayList<>(livros);
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public String getBiografia() {
        return biografia;
    }

    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }

    public void adicionarLivro(Livro livro) {
        if (!this.livros.contains(livro)) {
            this.livros.add(livro);
        }
    }

    @Override
    public String toString() {
        return "Autor{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", nacionalidade='" + nacionalidade + '\'' +
                '}';
    }
}
