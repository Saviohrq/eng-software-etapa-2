package com.biblioteca.enums;

/**
 * Enum que representa os possíveis status de um exemplar na biblioteca
 */
public enum StatusExemplar {
    DISPONIVEL("Disponível"),
    EMPRESTADO("Emprestado"),
    RESERVADO("Reservado"),
    MANUTENCAO("Em Manutenção");

    private final String descricao;

    StatusExemplar(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
