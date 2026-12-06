package com.desafio.pagamentos.strategy;

public class CartaoCreditoStrategy implements PagamentoStrategy {
    private String numeroCartao;
    private String nomeTitular;
    private String dataValidade;
    private String cvv;

    public CartaoCreditoStrategy(String numeroCartao, String nomeTitular, String dataValidade, String cvv) {
        this.numeroCartao = numeroCartao;
        this.nomeTitular = nomeTitular;
        this.dataValidade = dataValidade;
        this.cvv = cvv;
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.println("Processando pagamento de R$" + valor + " com Cartão de Crédito.");
        System.out.println("Número do Cartão: " + (numeroCartao != null && numeroCartao.length() >= 4 ? "**** " + numeroCartao.substring(numeroCartao.length() - 4) : "****")); // Formatação simples
        System.out.println("Titular: " + nomeTitular);
        System.out.println("Pagamento com Cartão de Crédito realizado com sucesso!");
    }
}
