package com.desafio.pagamentos.strategy;

public class BoletoStrategy implements PagamentoStrategy {
    private String numeroBoleto; // Simula o número do boleto gerado

    public BoletoStrategy(String numeroBoleto) {
        this.numeroBoleto = numeroBoleto;
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.println("Processando pagamento de R$" + valor + " com Boleto.");
        System.out.println("Boleto gerado: " + numeroBoleto);
        System.out.println("Instruções: Pague este boleto em qualquer banco ou casa lotérica.");
        System.out.println("Pagamento com Boleto aguardando compensação!");
    }
}