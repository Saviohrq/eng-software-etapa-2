package com.pedidos.model.payment;

import com.pedidos.enums.StatusPagamento;
import com.pedidos.util.Constants;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

/**
 * Classe que representa um pagamento via boleto bancário
 */
public class PagamentoBoleto extends Pagamento {
    private String codigoBarras;
    private LocalDate dataVencimento;
    private String nossoNumero;

    public PagamentoBoleto() {
        super();
    }

    public PagamentoBoleto(int id, BigDecimal valor) {
        super(id, valor);
        this.dataVencimento = LocalDate.now().plusDays(Constants.DIAS_VENCIMENTO_BOLETO);
    }

    /**
     * Valida os dados do boleto
     * 
     * @return true se os dados são válidos
     */
    @Override
    public boolean validar() {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        if (dataVencimento == null || dataVencimento.isBefore(LocalDate.now())) {
            return false;
        }

        return true;
    }

    /**
     * Processa o pagamento via boleto
     * 
     * @return true se processado com sucesso
     */
    @Override
    public boolean processar() {
        if (!validar()) {
            this.status = StatusPagamento.RECUSADO;
            return false;
        }

        // Gera boleto antes de processar
        gerarBoleto();

        // Boleto fica pendente até confirmação de pagamento
        this.status = StatusPagamento.PENDENTE;

        System.out.println("Boleto gerado com sucesso");
        System.out.println("Código de Barras: " + codigoBarras);
        System.out.println("Nosso Número: " + nossoNumero);
        System.out.println("Vencimento: " + dataVencimento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

        return true;
    }

    /**
     * Gera o boleto bancário
     * 
     * @return código de barras gerado
     */
    public String gerarBoleto() {
        // Simula geração de código de barras (em produção, usar biblioteca específica)
        Random random = new Random();
        StringBuilder codigo = new StringBuilder();

        // Gera 47 dígitos para o código de barras
        for (int i = 0; i < 47; i++) {
            codigo.append(random.nextInt(10));
            if (i == 4 || i == 9 || i == 14 || i == 19 || i == 24 || i == 29 ||
                    i == 34 || i == 39 || i == 44) {
                codigo.append(" ");
            }
        }

        this.codigoBarras = codigo.toString().trim();

        // Gera nosso número (identificador único do boleto)
        this.nossoNumero = String.format("%010d", random.nextInt(1000000000));

        return this.codigoBarras;
    }

    /**
     * Confirma o pagamento do boleto
     */
    public void confirmarPagamento() {
        this.dataPagamento = LocalDateTime.now();
        this.status = StatusPagamento.APROVADO;
    }

    // Getters e Setters
    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public String getNossoNumero() {
        return nossoNumero;
    }

    public void setNossoNumero(String nossoNumero) {
        this.nossoNumero = nossoNumero;
    }

    @Override
    public String toString() {
        return "PagamentoBoleto{" +
                "id=" + id +
                ", valor=" + valor +
                ", dataVencimento=" + dataVencimento +
                ", nossoNumero='" + nossoNumero + '\'' +
                ", status=" + status +
                '}';
    }
}
