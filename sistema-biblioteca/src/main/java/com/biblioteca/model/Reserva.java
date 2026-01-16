package com.biblioteca.model;

import com.biblioteca.enums.StatusReserva;
import com.biblioteca.util.Constants;
import java.time.LocalDate;

/**
 * Classe que representa uma reserva de livro
 */
public class Reserva {
    private int id;
    private LocalDate dataSolicitacao;
    private LocalDate dataExpiracao;
    private StatusReserva status;
    private Usuario usuario;
    private Livro livro;

    public Reserva() {
        this.dataSolicitacao = LocalDate.now();
        this.dataExpiracao = this.dataSolicitacao.plusDays(Constants.DIAS_EXPIRACAO_RESERVA);
        this.status = StatusReserva.ATIVA;
    }

    public Reserva(int id, Usuario usuario, Livro livro) {
        this.id = id;
        this.dataSolicitacao = LocalDate.now();
        this.dataExpiracao = this.dataSolicitacao.plusDays(Constants.DIAS_EXPIRACAO_RESERVA);
        this.status = StatusReserva.ATIVA;
        this.usuario = usuario;
        this.livro = livro;
    }

    /**
     * Cancela a reserva
     * 
     * @return true se a reserva foi cancelada com sucesso
     */
    public boolean cancelar() {
        if (this.status == StatusReserva.ATIVA) {
            this.status = StatusReserva.CANCELADA;
            return true;
        }
        return false;
    }

    /**
     * Verifica se a reserva está expirada
     * 
     * @return true se a data atual for posterior à data de expiração
     */
    public boolean verificarExpiracao() {
        if (this.status == StatusReserva.ATIVA && LocalDate.now().isAfter(this.dataExpiracao)) {
            this.status = StatusReserva.EXPIRADA;
            return true;
        }
        return this.status == StatusReserva.EXPIRADA;
    }

    /**
     * Conclui a reserva (quando o livro é emprestado)
     */
    public void concluir() {
        if (this.status == StatusReserva.ATIVA) {
            this.status = StatusReserva.CONCLUIDA;
        }
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDataSolicitacao() {
        return dataSolicitacao;
    }

    public void setDataSolicitacao(LocalDate dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
    }

    public LocalDate getDataExpiracao() {
        return dataExpiracao;
    }

    public void setDataExpiracao(LocalDate dataExpiracao) {
        this.dataExpiracao = dataExpiracao;
    }

    public StatusReserva getStatus() {
        return status;
    }

    public void setStatus(StatusReserva status) {
        this.status = status;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "id=" + id +
                ", dataSolicitacao=" + dataSolicitacao +
                ", dataExpiracao=" + dataExpiracao +
                ", status=" + status +
                '}';
    }
}
