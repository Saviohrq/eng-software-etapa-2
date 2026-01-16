package com.biblioteca.util;

/**
 * Classe que contém constantes utilizadas no sistema da biblioteca
 */
public class Constants {

    // Constantes de prazo
    public static final int DIAS_EXPIRACAO_RESERVA = 7;
    public static final int DIAS_EMPRESTIMO_ALUNO = 14;
    public static final int DIAS_EMPRESTIMO_PROFESSOR = 30;
    public static final int DIAS_EMPRESTIMO_FUNCIONARIO = 30;

    // Constantes de multa
    public static final double VALOR_MULTA_POR_DIA = 2.00;

    // Constantes de renovação
    public static final int MAX_RENOVACOES = 2;

    private Constants() {
        // Classe utilitária - construtor privado
    }
}
