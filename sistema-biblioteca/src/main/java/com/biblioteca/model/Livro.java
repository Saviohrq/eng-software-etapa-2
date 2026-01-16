package com.biblioteca.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe que representa um livro no acervo da biblioteca
 */
public class Livro {
    private String isbn;
    private String titulo;
    private int anoPublicacao;
    private int edicao;
    private int numPaginas;
    private List<Autor> autores;
    private Editora editora;
    private List<Exemplar> exemplares;

    public Livro() {
        this.autores = new ArrayList<>();
        this.exemplares = new ArrayList<>();
    }

    public Livro(String isbn, String titulo, int anoPublicacao, int edicao, int numPaginas) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.edicao = edicao;
        this.numPaginas = numPaginas;
        this.autores = new ArrayList<>();
        this.exemplares = new ArrayList<>();
    }

    /**
     * Consulta a disponibilidade do livro verificando se há exemplares disponíveis
     * 
     * @return true se houver pelo menos um exemplar disponível
     */
    public boolean consultarDisponibilidade() {
        return exemplares.stream()
                .anyMatch(Exemplar::verificarDisponibilidade);
    }

    /**
     * Retorna a quantidade de exemplares disponíveis
     * 
     * @return quantidade de exemplares disponíveis
     */
    public int getQuantidadeDisponivel() {
        return (int) exemplares.stream()
                .filter(Exemplar::verificarDisponibilidade)
                .count();
    }

    /**
     * Retorna a quantidade total de exemplares
     * 
     * @return quantidade total de exemplares
     */
    public int getQuantidadeTotal() {
        return exemplares.size();
    }

    // Getters e Setters
    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public void setNumPaginas(int numPaginas) {
        this.numPaginas = numPaginas;
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public void setAutores(List<Autor> autores) {
        this.autores = autores;
    }

    public void adicionarAutor(Autor autor) {
        if (!this.autores.contains(autor)) {
            this.autores.add(autor);
            autor.adicionarLivro(this);
        }
    }

    public Editora getEditora() {
        return editora;
    }

    public void setEditora(Editora editora) {
        this.editora = editora;
        if (editora != null) {
            editora.adicionarPublicacao(this);
        }
    }

    public List<Exemplar> getExemplares() {
        return exemplares;
    }

    public void setExemplares(List<Exemplar> exemplares) {
        this.exemplares = exemplares;
    }

    public void adicionarExemplar(Exemplar exemplar) {
        if (!this.exemplares.contains(exemplar)) {
            this.exemplares.add(exemplar);
        }
    }

    @Override
    public String toString() {
        return "Livro{" +
                "isbn='" + isbn + '\'' +
                ", titulo='" + titulo + '\'' +
                ", anoPublicacao=" + anoPublicacao +
                ", edicao=" + edicao +
                '}';
    }
}
