package com.biblioteca.enums;

/**
 * Enum que representa os possíveis status de uma reserva
 */
public enum StatusReserva {
    ATIVA("Ativa"),
    CANCELADA("Cancelada"),
    EXPIRADA("Expirada"),
    CONCLUIDA("Concluída");

    private final String descricao;

    StatusReserva(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
