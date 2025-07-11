package com.desafio.pagamentos.strategy;

public interface PagamentoStrategy {
    void processarPagamento(double valor);
}