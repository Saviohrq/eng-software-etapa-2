package com.biblioteca.model;

import com.biblioteca.enums.StatusExemplar;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa um exemplar físico de um livro
 */
public class Exemplar {
    private int id;
    private String codigoExemplar;
    private StatusExemplar status;
    private String localizacao;
    private Livro livro;
    private List<Emprestimo> emprestimos;

    public Exemplar() {
        this.status = StatusExemplar.DISPONIVEL;
        this.emprestimos = new ArrayList<>();
    }

    public Exemplar(int id, String codigoExemplar, String localizacao) {
        this.id = id;
        this.codigoExemplar = codigoExemplar;
        this.status = StatusExemplar.DISPONIVEL;
        this.localizacao = localizacao;
        this.emprestimos = new ArrayList<>();
    }

    /**
     * Verifica se o exemplar está disponível para empréstimo
     * 
     * @return true se o status for DISPONIVEL
     */
    public boolean verificarDisponibilidade() {
        return this.status == StatusExemplar.DISPONIVEL;
    }

    /**
     * Atualiza o status do exemplar
     * 
     * @param novoStatus Novo status a ser atribuído
     */
    public void atualizarStatus(StatusExemplar novoStatus) {
        this.status = novoStatus;
    }

    /**
     * Empresta o exemplar (muda status para EMPRESTADO)
     */
    public void emprestar() {
        if (verificarDisponibilidade()) {
            this.status = StatusExemplar.EMPRESTADO;
        }
    }

    /**
     * Devolve o exemplar (muda status para DISPONIVEL)
     */
    public void devolver() {
        if (this.status == StatusExemplar.EMPRESTADO) {
            this.status = StatusExemplar.DISPONIVEL;
        }
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigoExemplar() {
        return codigoExemplar;
    }

    public void setCodigoExemplar(String codigoExemplar) {
        this.codigoExemplar = codigoExemplar;
    }

    public StatusExemplar getStatus() {
        return status;
    }

    public void setStatus(StatusExemplar status) {
        this.status = status;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
        if (livro != null) {
            livro.adicionarExemplar(this);
        }
    }

    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public void setEmprestimos(List<Emprestimo> emprestimos) {
        this.emprestimos = emprestimos;
    }

    public void adicionarEmprestimo(Emprestimo emprestimo) {
        if (!this.emprestimos.contains(emprestimo)) {
            this.emprestimos.add(emprestimo);
        }
    }

    @Override
    public String toString() {
        return "Exemplar{" +
                "id=" + id +
                ", codigoExemplar='" + codigoExemplar + '\'' +
                ", status=" + status +
                ", localizacao='" + localizacao + '\'' +
                '}';
    }
}
