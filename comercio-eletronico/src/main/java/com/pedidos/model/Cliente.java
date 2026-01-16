package com.pedidos.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa um cliente do sistema
 */
public class Cliente {
    private int id;
    private String nome;
    private String email;
    private String cpf;
    private String telefone;
    private List<Pedido> pedidos;

    public Cliente() {
        this.pedidos = new ArrayList<>();
    }

    public Cliente(int id, String nome, String email, String cpf, String telefone) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.telefone = telefone;
        this.pedidos = new ArrayList<>();
    }

    /**
     * Realiza um novo pedido para o cliente
     * 
     * @param pedido Pedido a ser realizado
     * @return true se o pedido foi criado com sucesso
     */
    public boolean realizarPedido(Pedido pedido) {
        if (pedido != null && !this.pedidos.contains(pedido)) {
            this.pedidos.add(pedido);
            return true;
        }
        return false;
    }

    /**
     * Consulta todos os pedidos do cliente
     * 
     * @return Lista de pedidos
     */
    public List<Pedido> consultarPedidos() {
        return new ArrayList<>(pedidos);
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
