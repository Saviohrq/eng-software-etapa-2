package com.pedidos;

import com.pedidos.enums.StatusPedido;
import com.pedidos.model.*;
import com.pedidos.model.payment.*;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;

/**
 * Classe principal demonstrando o uso do sistema de pedidos
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Sistema de Gerenciamento de Pedidos ===\n");

        // Criando produtos
        Produto produto1 = new Produto(1, "Notebook Dell Inspiron",
                "Notebook i5, 8GB RAM, 256GB SSD",
                new BigDecimal("3499.90"), 10);

        Produto produto2 = new Produto(2, "Mouse Logitech MX Master",
                "Mouse sem fio ergonômico",
                new BigDecimal("349.90"), 25);

        Produto produto3 = new Produto(3, "Teclado Mecânico Keychron",
                "Teclado mecânico RGB",
                new BigDecimal("599.90"), 15);

        System.out.println("Produtos cadastrados:");
        System.out.println("- " + produto1.getNome() + " (R$ " + produto1.getPreco() +
                ") - Estoque: " + produto1.getEstoque());
        System.out.println("- " + produto2.getNome() + " (R$ " + produto2.getPreco() +
                ") - Estoque: " + produto2.getEstoque());
        System.out.println("- " + produto3.getNome() + " (R$ " + produto3.getPreco() +
                ") - Estoque: " + produto3.getEstoque());

        // Criando cliente
        Cliente cliente = new Cliente(1, "João Silva", "joao.silva@email.com",
                "123.456.789-00", "(11) 98765-4321");
        System.out.println("\nCliente: " + cliente.getNome() + " (" + cliente.getCpf() + ")");

        // Criando pedido
        System.out.println("\n=== Criando Pedido #1 ===");
        Pedido pedido = new Pedido(1, cliente);
        cliente.realizarPedido(pedido);

        // Adicionando itens ao pedido
        ItemPedido item1 = new ItemPedido(produto1, 1);
        ItemPedido item2 = new ItemPedido(produto2, 2);

        pedido.adicionarItem(item1);
        pedido.adicionarItem(item2);

        System.out.println("\nItens adicionados ao pedido:");
        for (ItemPedido item : pedido.getItens()) {
            System.out.println("- " + item.getProduto().getNome() +
                    " x" + item.getQuantidade() +
                    " = R$ " + item.getSubtotal());
        }

        System.out.println("\nValor Total: R$ " + pedido.getValorTotal());
        System.out.println("Status: " + pedido.getStatus().getDescricao());

        // Exemplo 1: Pagamento com Cartão de Crédito
        System.out.println("\n=== Processando Pagamento via Cartão ===");
        PagamentoCartao pagamentoCartao = new PagamentoCartao(
                1,
                pedido.getValorTotal(),
                "5555444433332222",
                "João Silva",
                "12/28",
                "123",
                3 // 3 parcelas
        );

        pedido.realizarPagamento(pagamentoCartao);

        System.out.println("\nEstoque após pedido #1:");
        System.out.println("- " + produto1.getNome() + ": " + produto1.getEstoque());
        System.out.println("- " + produto2.getNome() + ": " + produto2.getEstoque());

        // Exemplo 2: Pagamento com PIX
        System.out.println("\n\n=== Criando Pedido #2 ===");
        Cliente cliente2 = new Cliente(2, "Maria Santos", "maria.santos@email.com",
                "987.654.321-00", "(11) 91234-5678");

        Pedido pedido2 = new Pedido(2, cliente2);
        cliente2.realizarPedido(pedido2);

        ItemPedido item3 = new ItemPedido(produto3, 1);
        pedido2.adicionarItem(item3);

        System.out.println("Item: " + produto3.getNome() +
                " - R$ " + pedido2.getValorTotal());

        System.out.println("\n=== Processando Pagamento via PIX ===");
        PagamentoPix pagamentoPix = new PagamentoPix(2, pedido2.getValorTotal(),
                "maria.santos@email.com");

        pedido2.realizarPagamento(pagamentoPix);

        // Exemplo 3: Pagamento com Boleto
        System.out.println("\n\n=== Criando Pedido #3 ===");
        Cliente cliente3 = new Cliente(3, "Pedro Oliveira", "pedro@email.com",
                "111.222.333-44", "(11) 99999-8888");

        Pedido pedido3 = new Pedido(3, cliente3);
        cliente3.realizarPedido(pedido3);

        ItemPedido item4 = new ItemPedido(produto2, 1);
        ItemPedido item5 = new ItemPedido(produto3, 1);
        pedido3.adicionarItem(item4);
        pedido3.adicionarItem(item5);

        System.out.println("Valor Total: R$ " + pedido3.getValorTotal());

        System.out.println("\n=== Processando Pagamento via Boleto ===");
        PagamentoBoleto pagamentoBoleto = new PagamentoBoleto(3, pedido3.getValorTotal());

        pedido3.realizarPagamento(pagamentoBoleto);

        // Resumo dos pedidos
        System.out.println("\n\n=== Resumo dos Pedidos ===");
        System.out.println("\nCliente: " + cliente.getNome());
        System.out.println("Total de pedidos: " + cliente.consultarPedidos().size());
        for (Pedido p : cliente.consultarPedidos()) {
            System.out.println("- Pedido #" + p.getId() + ": R$ " + p.getValorTotal() +
                    " [" + p.getStatus().getDescricao() + "]");
        }

        // Estoque final
        System.out.println("\n=== Estoque Final ===");
        System.out.println("- " + produto1.getNome() + ": " + produto1.getEstoque() + " unidades");
        System.out.println("- " + produto2.getNome() + ": " + produto2.getEstoque() + " unidades");
        System.out.println("- " + produto3.getNome() + ": " + produto3.getEstoque() + " unidades");

        System.out.println("\n=== Fim da Demonstração ===");
    }
}
