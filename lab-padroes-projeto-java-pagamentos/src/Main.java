package com.desafio.pagamentos;

import com.desafio.pagamentos.factory.PagamentoFactory;
import com.desafio.pagamentos.strategy.PagamentoStrategy;

public class Main {
    public static void main(String[] args) {
        PagamentoService pagamentoService = new PagamentoService();
        double valorCompra = 150.75;

        System.out.println("--- Compra 1: Pagamento com Cartão de Crédito ---");
        PagamentoStrategy cartaoCredito = PagamentoFactory.criarPagamentoStrategy("CREDITO");
        pagamentoService.setPagamentoStrategy(cartaoCredito);
        pagamentoService.realizarPagamento(valorCompra);
        System.out.println("\n");

        System.out.println("--- Compra 2: Pagamento com Boleto ---");
        PagamentoStrategy boleto = PagamentoFactory.criarPagamentoStrategy("BOLETO");
        pagamentoService.setPagamentoStrategy(boleto);
        pagamentoService.realizarPagamento(299.90); // Outro valor
        System.out.println("\n");

        System.out.println("--- Compra 3: Pagamento com PIX ---");
        PagamentoStrategy pix = PagamentoFactory.criarPagamentoStrategy("PIX");
        pagamentoService.setPagamentoStrategy(pix);
        pagamentoService.realizarPagamento(50.00); // Outro valor
        System.out.println("\n");

        // Exemplo de tipo de pagamento inválido (lançará exceção)
        try {
            System.out.println("--- Compra 4: Pagamento Inválido ---");
            PagamentoStrategy invalido = PagamentoFactory.criarPagamentoStrategy("BITCOIN");
            pagamentoService.setPagamentoStrategy(invalido);
            pagamentoService.realizarPagamento(10.00);
        } catch (IllegalArgumentException e) {
            System.err.println("Erro ao processar pagamento: " + e.getMessage());
        }
    }
}