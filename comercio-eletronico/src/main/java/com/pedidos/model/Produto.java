package com.pedidos.model;

import com.pedidos.util.Constants;
import java.math.BigDecimal;

/**
 * Classe que representa um produto do sistema
 */
public class Produto {
    private int id;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private int estoque;

    public Produto() {
        this.preco = BigDecimal.ZERO;
        this.estoque = 0;
    }

    public Produto(int id, String nome, String descricao, BigDecimal preco, int estoque) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.estoque = estoque;
    }

    /**
     * Atualiza o estoque do produto
     * 
     * @param quantidade Quantidade a ser adicionada (positivo) ou removida
     *                   (negativo)
     * @return true se a atualização foi bem-sucedida
     */
    public boolean atualizarEstoque(int quantidade) {
        int novoEstoque = this.estoque + quantidade;

        if (novoEstoque < Constants.ESTOQUE_MINIMO) {
            return false;
        }

        this.estoque = novoEstoque;
        return true;
    }

    /**
     * Consulta a disponibilidade do produto
     * 
     * @param quantidade Quantidade desejada
     * @return true se há estoque suficiente
     */
    public boolean consultarDisponibilidade(int quantidade) {
        return this.estoque >= quantidade && quantidade > 0;
    }

    /**
     * Verifica se o produto está disponível (tem estoque)
     * 
     * @return true se estoque > 0
     */
    public boolean consultarDisponibilidade() {
        return this.estoque > Constants.ESTOQUE_MINIMO;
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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", preco=" + preco +
                ", estoque=" + estoque +
                '}';
    }
}
