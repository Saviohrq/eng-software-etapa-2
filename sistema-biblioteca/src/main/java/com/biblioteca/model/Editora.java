package com.biblioteca.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa uma editora de livros
 */
public class Editora {
    private int id;
    private String nome;
    private String cnpj;
    private String endereco;
    private String telefone;
    private List<Livro> publicacoes;

    public Editora() {
        this.publicacoes = new ArrayList<>();
    }

    public Editora(int id, String nome, String cnpj, String endereco, String telefone) {
        this.id = id;
        this.nome = nome;
        this.cnpj = cnpj;
        this.endereco = endereco;
        this.telefone = telefone;
        this.publicacoes = new ArrayList<>();
    }

    /**
     * Consulta todas as publicações da editora
     * 
     * @return Lista de livros publicados
     */
    public List<Livro> consultarPublicacoes() {
        return new ArrayList<>(publicacoes);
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

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public List<Livro> getPublicacoes() {
        return publicacoes;
    }

    public void setPublicacoes(List<Livro> publicacoes) {
        this.publicacoes = publicacoes;
    }

    public void adicionarPublicacao(Livro livro) {
        if (!this.publicacoes.contains(livro)) {
            this.publicacoes.add(livro);
        }
    }

    @Override
    public String toString() {
        return "Editora{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cnpj='" + cnpj + '\'' +
                '}';
    }
}
