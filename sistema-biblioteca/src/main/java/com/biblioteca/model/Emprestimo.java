package com.biblioteca.model;

import com.biblioteca.enums.StatusEmprestimo;
import com.biblioteca.util.Constants;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Classe que representa um empréstimo de exemplar
 */
public class Emprestimo {
    private int id;
    private LocalDate dataRetirada;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucaoEfetiva;
    private StatusEmprestimo status;
    private int numeroRenovacoes;
    private Usuario usuario;
    private Exemplar exemplar;

    public Emprestimo() {
        this.status = StatusEmprestimo.ATIVO;
        this.numeroRenovacoes = 0;
    }

    public Emprestimo(int id, Usuario usuario, Exemplar exemplar) {
        this.id = id;
        this.dataRetirada = LocalDate.now();
        this.usuario = usuario;
        this.exemplar = exemplar;
        this.status = StatusEmprestimo.ATIVO;
        this.numeroRenovacoes = 0;

        // Calcula data de devolução prevista com base no tipo de usuário
        if (usuario != null && usuario.getTipo() != null) {
            this.dataDevolucaoPrevista = this.dataRetirada.plusDays(
                    usuario.getTipo().getDiasEmprestimo());
        }
    }

    /**
     * Renova o empréstimo, estendendo o prazo de devolução
     * 
     * @return true se a renovação foi bem-sucedida
     */
    public boolean renovar() {
        if (this.status != StatusEmprestimo.ATIVO) {
            return false;
        }

        if (this.numeroRenovacoes >= Constants.MAX_RENOVACOES) {
            return false;
        }

        // Estende o prazo com base no tipo de usuário
        if (usuario != null && usuario.getTipo() != null) {
            this.dataDevolucaoPrevista = this.dataDevolucaoPrevista.plusDays(
                    usuario.getTipo().getDiasEmprestimo());
            this.numeroRenovacoes++;
            this.status = StatusEmprestimo.RENOVADO;
            return true;
        }

        return false;
    }

    /**
     * Registra a devolução do exemplar
     * 
     * @return true se a devolução foi registrada com sucesso
     */
    public boolean devolver() {
        if (this.status == StatusEmprestimo.ATIVO || this.status == StatusEmprestimo.ATRASADO
                || this.status == StatusEmprestimo.RENOVADO) {
            this.dataDevolucaoEfetiva = LocalDate.now();
            this.status = StatusEmprestimo.DEVOLVIDO;

            // Atualiza status do exemplar
            if (exemplar != null) {
                exemplar.devolver();
            }

            return true;
        }
        return false;
    }

    /**
     * Calcula a multa por atraso na devolução
     * 
     * @return valor da multa em reais
     */
    public double calcularMulta() {
        LocalDate dataReferencia = (dataDevolucaoEfetiva != null)
                ? dataDevolucaoEfetiva
                : LocalDate.now();

        if (dataReferencia.isAfter(dataDevolucaoPrevista)) {
            long diasAtraso = ChronoUnit.DAYS.between(dataDevolucaoPrevista, dataReferencia);
            return diasAtraso * Constants.VALOR_MULTA_POR_DIA;
        }

        return 0.0;
    }

    /**
     * Verifica se o empréstimo está atrasado
     * 
     * @return true se estiver atrasado
     */
    public boolean estaAtrasado() {
        if (dataDevolucaoEfetiva == null && LocalDate.now().isAfter(dataDevolucaoPrevista)) {
            this.status = StatusEmprestimo.ATRASADO;
            return true;
        }
        return false;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public void setDataRetirada(LocalDate dataRetirada) {
        this.dataRetirada = dataRetirada;
    }

    public LocalDate getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

    public void setDataDevolucaoPrevista(LocalDate dataDevolucaoPrevista) {
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }

    public LocalDate getDataDevolucaoEfetiva() {
        return dataDevolucaoEfetiva;
    }

    public void setDataDevolucaoEfetiva(LocalDate dataDevolucaoEfetiva) {
        this.dataDevolucaoEfetiva = dataDevolucaoEfetiva;
    }

    public StatusEmprestimo getStatus() {
        return status;
    }

    public void setStatus(StatusEmprestimo status) {
        this.status = status;
    }

    public int getNumeroRenovacoes() {
        return numeroRenovacoes;
    }

    public void setNumeroRenovacoes(int numeroRenovacoes) {
        this.numeroRenovacoes = numeroRenovacoes;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Exemplar getExemplar() {
        return exemplar;
    }

    public void setExemplar(Exemplar exemplar) {
        this.exemplar = exemplar;
    }

    @Override
    public String toString() {
        return "Emprestimo{" +
                "id=" + id +
                ", dataRetirada=" + dataRetirada +
                ", dataDevolucaoPrevista=" + dataDevolucaoPrevista +
                ", status=" + status +
                ", multa=" + calcularMulta() +
                '}';
    }
}
