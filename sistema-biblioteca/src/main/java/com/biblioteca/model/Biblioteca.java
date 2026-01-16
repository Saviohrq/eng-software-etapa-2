package com.biblioteca.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe que representa uma biblioteca
 */
public class Biblioteca {
    private int id;
    private String nome;
    private String endereco;
    private String telefone;
    private List<Exemplar> exemplares;

    public Biblioteca() {
        this.exemplares = new ArrayList<>();
    }

    public Biblioteca(int id, String nome, String endereco, String telefone) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.exemplares = new ArrayList<>();
    }

    /**
     * Cadastra um novo exemplar na biblioteca
     * 
     * @param exemplar Exemplar a ser cadastrado
     * @return true se o cadastro foi realizado com sucesso
     */
    public boolean cadastrarExemplar(Exemplar exemplar) {
        if (exemplar != null && !this.exemplares.contains(exemplar)) {
            this.exemplares.add(exemplar);
            return true;
        }
        return false;
    }

    /**
     * Consulta o acervo da biblioteca
     * 
     * @return Lista de todos os exemplares
     */
    public List<Exemplar> consultarAcervo() {
        return new ArrayList<>(exemplares);
    }

    /**
     * Consulta exemplares disponíveis
     * 
     * @return Lista de exemplares com status DISPONIVEL
     */
    public List<Exemplar> consultarExemplaresDisponiveis() {
        return exemplares.stream()
                .filter(Exemplar::verificarDisponibilidade)
                .collect(Collectors.toList());
    }

    /**
     * Busca exemplares por livro
     * 
     * @param livro Livro para buscar exemplares
     * @return Lista de exemplares do livro
     */
    public List<Exemplar> buscarExemplaresPorLivro(Livro livro) {
        return exemplares.stream()
                .filter(e -> e.getLivro() != null && e.getLivro().equals(livro))
                .collect(Collectors.toList());
    }

    /**
     * Busca exemplar por código
     * 
     * @param codigo Código do exemplar
     * @return Exemplar encontrado ou null
     */
    public Exemplar buscarExemplarPorCodigo(String codigo) {
        return exemplares.stream()
                .filter(e -> e.getCodigoExemplar().equals(codigo))
                .findFirst()
                .orElse(null);
    }

    /**
     * Remove um exemplar do acervo
     * 
     * @param exemplar Exemplar a ser removido
     * @return true se foi removido com sucesso
     */
    public boolean removerExemplar(Exemplar exemplar) {
        return this.exemplares.remove(exemplar);
    }

    /**
     * Retorna estatísticas do acervo
     * 
     * @return String com estatísticas
     */
    public String obterEstatisticas() {
        int total = exemplares.size();
        int disponiveis = (int) exemplares.stream()
                .filter(Exemplar::verificarDisponibilidade)
                .count();

        return String.format("Total de exemplares: %d\nDisponíveis: %d\nEmprestados: %d",
                total, disponiveis, total - disponiveis);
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

    public List<Exemplar> getExemplares() {
        return exemplares;
    }

    public void setExemplares(List<Exemplar> exemplares) {
        this.exemplares = exemplares;
    }

    @Override
    public String toString() {
        return "Biblioteca{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", endereco='" + endereco + '\'' +
                ", totalExemplares=" + exemplares.size() +
                '}';
    }
}
