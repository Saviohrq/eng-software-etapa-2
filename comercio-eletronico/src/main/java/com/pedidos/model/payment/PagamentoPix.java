package com.pedidos.model.payment;

import com.pedidos.enums.StatusPagamento;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Classe que representa um pagamento via PIX
 */
public class PagamentoPix extends Pagamento {
    private String chavePix;
    private String qrCode;

    public PagamentoPix() {
        super();
    }

    public PagamentoPix(int id, BigDecimal valor, String chavePix) {
        super(id, valor);
        this.chavePix = chavePix;
    }

    /**
     * Valida os dados do PIX
     * 
     * @return true se os dados são válidos
     */
    @Override
    public boolean validar() {
        if (chavePix == null || chavePix.trim().isEmpty()) {
            return false;
        }
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        return true;
    }

    /**
     * Processa o pagamento via PIX
     * 
     * @return true se processado com sucesso
     */
    @Override
    public boolean processar() {
        if (!validar()) {
            this.status = StatusPagamento.RECUSADO;
            return false;
        }

        // Gera QR Code antes de processar
        gerarQRCode();

        // Simula processamento instantâneo do PIX
        this.dataPagamento = LocalDateTime.now();
        this.status = StatusPagamento.APROVADO;

        System.out.println("Pagamento processado via PIX");
        System.out.println("Chave PIX: " + chavePix);
        System.out.println("QR Code gerado: " + qrCode);

        return true;
    }

    /**
     * Gera o QR Code para pagamento PIX
     * 
     * @return QR Code gerado
     */
    public String gerarQRCode() {
        // Simula geração de QR Code (em produção, usar biblioteca específica)
        this.qrCode = "PIX-" + UUID.randomUUID().toString().toUpperCase().substring(0, 8);
        return this.qrCode;
    }

    // Getters e Setters
    public String getChavePix() {
        return chavePix;
    }

    public void setChavePix(String chavePix) {
        this.chavePix = chavePix;
    }

    public String getQrCode() {
        return qrCode;
    }

    public void setQrCode(String qrCode) {
        this.qrCode = qrCode;
    }

    @Override
    public String toString() {
        return "PagamentoPix{" +
                "id=" + id +
                ", valor=" + valor +
                ", chavePix='" + chavePix + '\'' +
                ", qrCode='" + qrCode + '\'' +
                ", status=" + status +
                '}';
    }
}
