package com.pedidos.model.payment;

import com.pedidos.enums.StatusPagamento;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Classe abstrata que representa um pagamento
 */
public abstract class Pagamento {
    protected int id;
    protected BigDecimal valor;
    protected LocalDateTime dataPagamento;
    protected StatusPagamento status;

    public Pagamento() {
        this.valor = BigDecimal.ZERO;
        this.status = StatusPagamento.PENDENTE;
    }

    public Pagamento(int id, BigDecimal valor) {
        this.id = id;
        this.valor = valor;
        this.status = StatusPagamento.PENDENTE;
    }

    /**
     * Processa o pagamento (método abstrato)
     * 
     * @return true se processado com sucesso
     */
    public abstract boolean processar();

    /**
     * Valida os dados do pagamento (método abstrato)
     * 
     * @return true se os dados são válidos
     */
    public abstract boolean validar();

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDateTime getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDateTime dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public StatusPagamento getStatus() {
        return status;
    }

    public void setStatus(StatusPagamento status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Pagamento{" +
                "id=" + id +
                ", valor=" + valor +
                ", status=" + status +
                ", dataPagamento=" + dataPagamento +
                '}';
    }
}
