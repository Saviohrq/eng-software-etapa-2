package com.pedidos.model;

import java.math.BigDecimal;

/**
 * Classe que representa um item de pedido
 */
public class ItemPedido {
    private int quantidade;
    private BigDecimal precoUnitario;
    private BigDecimal subtotal;
    private Produto produto;

    public ItemPedido() {
        this.precoUnitario = BigDecimal.ZERO;
        this.subtotal = BigDecimal.ZERO;
    }

    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = produto.getPreco();
        this.subtotal = calcularSubtotal();
    }

    public ItemPedido(Produto produto, int quantidade, BigDecimal precoUnitario) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.subtotal = calcularSubtotal();
    }

    /**
     * Calcula o subtotal do item (quantidade * preço unitário)
     * 
     * @return subtotal calculado
     */
    public BigDecimal calcularSubtotal() {
        this.subtotal = this.precoUnitario.multiply(BigDecimal.valueOf(this.quantidade));
        return this.subtotal;
    }

    // Getters e Setters
    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
        calcularSubtotal(); // Recalcula automaticamente
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(BigDecimal precoUnitario) {
        this.precoUnitario = precoUnitario;
        calcularSubtotal(); // Recalcula automaticamente
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
        if (produto != null) {
            this.precoUnitario = produto.getPreco();
            calcularSubtotal();
        }
    }

    @Override
    public String toString() {
        return "ItemPedido{" +
                "produto=" + (produto != null ? produto.getNome() : "null") +
                ", quantidade=" + quantidade +
                ", precoUnitario=" + precoUnitario +
                ", subtotal=" + subtotal +
                '}';
    }
}
