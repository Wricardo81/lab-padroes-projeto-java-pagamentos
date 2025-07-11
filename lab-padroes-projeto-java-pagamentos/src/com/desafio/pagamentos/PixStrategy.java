package com.desafio.pagamentos.strategy;

public class PixStrategy implements PagamentoStrategy {
    private String chavePix; // Simula a chave PIX (CPF, CNPJ, E-mail, Telefone, Chave Aleatória)

    public PixStrategy(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.println("Processando pagamento de R$" + valor + " com PIX.");
        System.out.println("Chave PIX para pagamento: " + chavePix);
        System.out.println("Instruções: Escaneie o QR Code ou use a chave PIX para completar o pagamento.");
        System.out.println("Pagamento com PIX realizado com sucesso!");
    }
}