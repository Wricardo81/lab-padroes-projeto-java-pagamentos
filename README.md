# Java Payment Design Patterns

![Java](https://img.shields.io/badge/Java-17-orange)
![Tests](https://img.shields.io/badge/Validated_tests-12-brightgreen)
![Project](https://img.shields.io/badge/Project-Educational-blue)

[Português](#portugues) | [English](#english)

## Portugues

### Visão geral

Laboratório de programação orientada a objetos em Java,
dedicado à aplicação de padrões de projeto em um sistema
simulado de pagamentos.

O projeto explora a separação de responsabilidades,
o polimorfismo e a criação centralizada de estratégias.

### Funcionalidades

- Estratégias de pagamento por PIX, boleto e cartão.
- Seleção de estratégias por uma fábrica centralizada.
- Serviço de pagamento desacoplado das implementações.
- Tratamento de tipos de pagamento inválidos.
- Mascaramento de dados de cartão na saída.
- Testes automatizados sem frameworks externos.

### Arquitetura

```mermaid
flowchart LR
    A[Main] --> B[PagamentoFactory]
    A --> C[PagamentoService]
    B --> D[PagamentoStrategy]
    C --> D
    D --> E[PixStrategy]
    D --> F[BoletoStrategy]
    D --> G[CartaoCreditoStrategy]
```

O padrão Strategy permite alternar comportamentos de pagamento.
A fábrica estática encapsula a criação das estratégias,
aproximando-se da abordagem Simple Factory.

O desafio original utiliza a denominação Factory Method.

### Tecnologias

- Java 17
- Programação orientada a objetos
- Strategy e criação centralizada de objetos
- Git e GitHub
- Testes Java independentes de frameworks

### Estrutura

```text
.
|-- lab-padroes-projeto-java-pagamentos/
|   `-- src/
|-- tests/
|   `-- PaymentTests.java
|-- .gitignore
`-- README.md
```

### Compilação e testes

Pré-requisito: JDK 17 disponível no PATH.

Na raiz do repositório, usando PowerShell:

```powershell
New-Item -ItemType Directory -Force build | Out-Null
$sources = @(Get-ChildItem ./lab-padroes-projeto-java-pagamentos/src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
javac -encoding UTF-8 -Xlint:all -d build @sources ./tests/PaymentTests.java
java -cp build PaymentTests
```

A suíte foi validada com 12 testes aprovados em ambiente
isolado com JDK 17.

### Limitações

Projeto educacional. Não realiza transações financeiras reais,
não integra gateways e não deve receber dados reais de cartões.

Não representa uma implementação certificada de pagamentos.

## English

### Overview

An educational Java project exploring object-oriented
programming and design patterns through simulated payments.

### Features

- PIX, bank slip and credit card strategies.
- Centralized strategy creation.
- Decoupled payment service.
- Invalid payment type handling.
- Card data masking.
- Framework-independent automated tests.

### Architecture

PaymentStrategy defines the common behavior.
Concrete strategies implement payment-specific logic.
PagamentoService delegates processing to the selected strategy.
PagamentoFactory centralizes object creation.

The static factory is closer to Simple Factory, while the
original exercise uses the Factory Method terminology.

### Technology and validation

Java 17, object-oriented programming, Git and GitHub.

Use the PowerShell commands in the Portuguese section to
compile the source files and execute the test suite.

Validation: 12 automated tests passed in an isolated JDK 17
environment.

### Limitations

This is an educational simulation, not a real payment gateway.
Do not use real cardholder information.

### Author

Ricardo Santos - [GitHub](https://github.com/Wricardo81)
