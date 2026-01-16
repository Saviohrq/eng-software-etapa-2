package com.biblioteca.enums;

/**
 * Enum que representa os possíveis status de um empréstimo
 */
public enum StatusEmprestimo {
    ATIVO("Ativo"),
    DEVOLVIDO("Devolvido"),
    ATRASADO("Atrasado"),
    RENOVADO("Renovado");

    private final String descricao;

    StatusEmprestimo(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
