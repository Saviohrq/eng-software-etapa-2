package com.pedidos.model.payment;

import com.pedidos.enums.StatusPagamento;
import com.pedidos.util.Constants;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Classe que representa um pagamento via cartão de crédito
 */
public class PagamentoCartao extends Pagamento {
    private String numeroCartao;
    private String nomeTitular;
    private String validade;
    private String cvv;
    private int parcelas;

    public PagamentoCartao() {
        super();
        this.parcelas = 1;
    }

    public PagamentoCartao(int id, BigDecimal valor, String numeroCartao,
            String nomeTitular, String validade, String cvv, int parcelas) {
        super(id, valor);
        this.numeroCartao = numeroCartao;
        this.nomeTitular = nomeTitular;
        this.validade = validade;
        this.cvv = cvv;
        this.parcelas = parcelas;
    }

    /**
     * Valida os dados do cartão
     * 
     * @return true se todos os dados são válidos
     */
    @Override
    public boolean validar() {
        // Validação básica dos dados do cartão
        if (numeroCartao == null || numeroCartao.length() < 13) {
            return false;
        }
        if (nomeTitular == null || nomeTitular.trim().isEmpty()) {
            return false;
        }
        if (validade == null || !validade.matches("\\d{2}/\\d{2}")) {
            return false;
        }
        if (cvv == null || cvv.length() < 3) {
            return false;
        }
        if (parcelas < 1 || parcelas > Constants.PARCELAS_MAXIMAS_CARTAO) {
            return false;
        }
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        return true;
    }

    /**
     * Processa o pagamento via cartão
     * 
     * @return true se processado com sucesso
     */
    @Override
    public boolean processar() {
        if (!validar()) {
            this.status = StatusPagamento.RECUSADO;
            return false;
        }

        // Simula processamento do pagamento
        this.dataPagamento = LocalDateTime.now();
        this.status = StatusPagamento.APROVADO;

        System.out.println("Pagamento processado via Cartão de Crédito");
        System.out.println("Titular: " + nomeTitular);
        System.out.println("Parcelas: " + parcelas + "x de R$ " +
                getValorParcela().setScale(2));

        return true;
    }

    /**
     * Calcula o valor de cada parcela
     * 
     * @return valor da parcela
     */
    public BigDecimal getValorParcela() {
        if (parcelas <= 1) {
            return valor;
        }

        // Aplica juros se parcelado
        BigDecimal valorComJuros = valor.multiply(
                BigDecimal.ONE.add(BigDecimal.valueOf(Constants.TAXA_JUROS_PARCELA)));

        return valorComJuros.divide(BigDecimal.valueOf(parcelas),
                BigDecimal.ROUND_HALF_UP);
    }

    // Getters e Setters
    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public String getValidade() {
        return validade;
    }

    public void setValidade(String validade) {
        this.validade = validade;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public int getParcelas() {
        return parcelas;
    }

    public void setParcelas(int parcelas) {
        this.parcelas = parcelas;
    }

    @Override
    public String toString() {
        return "PagamentoCartao{" +
                "id=" + id +
                ", valor=" + valor +
                ", titular='" + nomeTitular + '\'' +
                ", parcelas=" + parcelas +
                ", status=" + status +
                '}';
    }
}
