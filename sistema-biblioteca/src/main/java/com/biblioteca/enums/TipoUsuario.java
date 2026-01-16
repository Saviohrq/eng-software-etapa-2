package com.biblioteca.enums;

/**
 * Enum que representa os tipos de usuário da biblioteca
 */
public enum TipoUsuario {
    ALUNO("Aluno", 14),
    PROFESSOR("Professor", 30),
    FUNCIONARIO("Funcionário", 30);

    private final String descricao;
    private final int diasEmprestimo;

    TipoUsuario(String descricao, int diasEmprestimo) {
        this.descricao = descricao;
        this.diasEmprestimo = diasEmprestimo;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getDiasEmprestimo() {
        return diasEmprestimo;
    }
}
