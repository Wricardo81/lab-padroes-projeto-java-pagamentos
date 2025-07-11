# lab-padroes-projeto-java-pagamentos
Sistema de Pagamento demonstrando os Padrões de Projeto Strategy e Factory Method em Java.


# Sistema de Pagamento com Padrões de Projeto em Java

Este projeto demonstra a implementação de um sistema de pagamento simples utilizando os Padrões de Projeto **Strategy** e **Factory Method** em Java puro.

## Padrões de Projeto Aplicados

### 1. Strategy
- **Propósito**: Define uma família de algoritmos, encapsula cada um deles e os torna intercambiáveis. O padrão Strategy permite que o algoritmo varie independentemente dos clientes que o utilizam.
- **Implementação**:
    - `PagamentoStrategy` (Interface): Contrato para todas as formas de pagamento.
    - `CartaoCreditoStrategy`, `BoletoStrategy`, `PixStrategy` (Classes Concretas): Implementações específicas da lógica de processamento de pagamento.
    - `PagamentoService` (Contexto): Utiliza uma `PagamentoStrategy` para realizar o pagamento, sem precisar saber os detalhes da implementação.

### 2. Factory Method
- **Propósito**: Define uma interface para criar um objeto, mas permite que as subclasses decidam qual classe instanciar. O Factory Method permite que uma classe delegue a criação de instâncias para suas subclasses.
- **Implementação**:
    - `PagamentoFactory`: Uma classe estática que, com base em um tipo de pagamento (string), retorna a instância correta da `PagamentoStrategy`, encapsulando a lógica de criação.

## Estrutura do Projeto
