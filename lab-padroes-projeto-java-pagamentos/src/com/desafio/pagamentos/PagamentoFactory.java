package com.desafio.pagamentos.factory;

import com.desafio.pagamentos.strategy.BoletoStrategy;
import com.desafio.pagamentos.strategy.CartaoCreditoStrategy;
import com.desafio.pagamentos.strategy.PagamentoStrategy;
import com.desafio.pagamentos.strategy.PixStrategy;

public class PagamentoFactory {

    public static PagamentoStrategy criarPagamentoStrategy(String tipoPagamento) {
        switch (tipoPagamento.toUpperCase()) {
            case "CREDITO":
                // Em um cenário real, você pediria os dados do cartão aqui
                return new CartaoCreditoStrategy("1111222233334444", "JOAO DA SILVA", "12/25", "123");
            case "BOLETO":
                // Em um cenário real, o número do boleto seria gerado
                return new BoletoStrategy("98765432109876543210");
            case "PIX":
                // Em um cenário real, a chave PIX seria fornecida
                return new PixStrategy("chavepix@exemplo.com");
            default:
                throw new IllegalArgumentException("Tipo de pagamento desconhecido: " + tipoPagamento);
        }
    }
}