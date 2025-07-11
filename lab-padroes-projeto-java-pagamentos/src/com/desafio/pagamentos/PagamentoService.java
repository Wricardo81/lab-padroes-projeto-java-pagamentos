package com.desafio.pagamentos;

import com.desafio.pagamentos.strategy.PagamentoStrategy;

public class PagamentoService {
    private PagamentoStrategy strategy;

    public void setPagamentoStrategy(PagamentoStrategy strategy) {
        this.strategy = strategy;
    }

    public void realizarPagamento(double valor) {
        if (strategy == null) {
            throw new IllegalStateException("Nenhuma estratégia de pagamento definida.");
        }
        strategy.processarPagamento(valor);
    }
}