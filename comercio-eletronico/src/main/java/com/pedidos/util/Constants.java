package com.pedidos.util;

/**
 * Classe que contém constantes utilizadas no sistema de pedidos
 */
public class Constants {

    // Constantes de estoque
    public static final int ESTOQUE_MINIMO = 0;

    // Constantes de pagamento
    public static final int PARCELAS_MAXIMAS_CARTAO = 12;
    public static final int DIAS_VENCIMENTO_BOLETO = 3;

    // Taxas
    public static final double TAXA_JUROS_PARCELA = 0.015; // 1.5% ao mês

    private Constants() {
        // Classe utilitária - construtor privado
    }
}
