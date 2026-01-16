package com.pedidos.model;

import com.pedidos.enums.StatusPedido;
import com.pedidos.model.payment.Pagamento;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa um pedido no sistema
 */
public class Pedido {
    private int id;
    private LocalDateTime dataPedido;
    private StatusPedido status;
    private BigDecimal valorTotal;
    private Cliente cliente;
    private List<ItemPedido> itens;
    private Pagamento pagamento;

    public Pedido() {
        this.dataPedido = LocalDateTime.now();
        this.status = StatusPedido.PENDENTE;
        this.valorTotal = BigDecimal.ZERO;
        this.itens = new ArrayList<>();
    }

    public Pedido(int id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
        this.dataPedido = LocalDateTime.now();
        this.status = StatusPedido.PENDENTE;
        this.valorTotal = BigDecimal.ZERO;
        this.itens = new ArrayList<>();
    }

    /**
     * Adiciona um item ao pedido
     * 
     * @param item Item a ser adicionado
     * @return true se o item foi adicionado com sucesso
     */
    public boolean adicionarItem(ItemPedido item) {
        if (item == null || item.getProduto() == null) {
            return false;
        }

        // Verifica disponibilidade no estoque
        Produto produto = item.getProduto();
        if (!produto.consultarDisponibilidade(item.getQuantidade())) {
            System.out.println("Produto " + produto.getNome() + " sem estoque suficiente!");
            return false;
        }

        this.itens.add(item);
        calcularTotal();
        return true;
    }

    /**
     * Remove um item do pedido
     * 
     * @param item Item a ser removido
     * @return true se o item foi removido com sucesso
     */
    public boolean removerItem(ItemPedido item) {
        boolean removido = this.itens.remove(item);
        if (removido) {
            calcularTotal();
        }
        return removido;
    }

    /**
     * Calcula o valor total do pedido
     * 
     * @return valor total calculado
     */
    public BigDecimal calcularTotal() {
        this.valorTotal = BigDecimal.ZERO;

        for (ItemPedido item : itens) {
            this.valorTotal = this.valorTotal.add(item.getSubtotal());
        }

        return this.valorTotal;
    }

    /**
     * Realiza o pagamento do pedido
     * 
     * @param pagamento Forma de pagamento escolhida
     * @return true se o pagamento foi processado com sucesso
     */
    public boolean realizarPagamento(Pagamento pagamento) {
        if (pagamento == null || this.itens.isEmpty()) {
            return false;
        }

        // Define o valor do pagamento igual ao total do pedido
        pagamento.setValor(this.valorTotal);
        this.pagamento = pagamento;

        // Tenta processar o pagamento
        boolean sucesso = pagamento.processar();

        if (sucesso) {
            // Atualiza status do pedido
            this.status = StatusPedido.CONFIRMADO;

            // Atualiza estoque dos produtos
            for (ItemPedido item : itens) {
                item.getProduto().atualizarEstoque(-item.getQuantidade());
            }

            System.out.println("\nPedido #" + id + " confirmado com sucesso!");
        } else {
            this.status = StatusPedido.CANCELADO;
            System.out.println("\nPagamento recusado. Pedido cancelado.");
        }

        return sucesso;
    }

    /**
     * Cancela o pedido
     */
    public void cancelar() {
        if (this.status == StatusPedido.PENDENTE || this.status == StatusPedido.CONFIRMADO) {
            this.status = StatusPedido.CANCELADO;

            // Se já havia pagamento aprovado, devolve estoque
            if (this.status == StatusPedido.CONFIRMADO) {
                for (ItemPedido item : itens) {
                    item.getProduto().atualizarEstoque(item.getQuantidade());
                }
            }
        }
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(LocalDateTime dataPedido) {
        this.dataPedido = dataPedido;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public void setStatus(StatusPedido status) {
        this.status = status;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedido> itens) {
        this.itens = itens;
        calcularTotal();
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", dataPedido=" + dataPedido +
                ", status=" + status +
                ", valorTotal=" + valorTotal +
                ", quantidadeItens=" + itens.size() +
                '}';
    }
}
