# Banco Simples em Java

Um projeto simples de banco em Java que simula operações bancárias básicas com suporte a cheque especial.

## Funcionalidades

- Criação de conta bancária com depósito inicial
- Consulta de saldo
- Depósito de valores
- Saque com tratamento de cheque especial
- Pagamento de boletos
- Visualização de informações do cheque especial (limite, usado e disponível)
- Resumo completo da conta

## Regras do Cheque Especial

- Se o depósito inicial for ≤ R$500, o limite do cheque especial é R$50
- Se o depósito inicial for > R$500, o limite é 50% do valor depositado
- Ao usar o cheque especial, é cobrada uma taxa de 20% sobre o valor utilizado do limite

## Como Executar

1. Certifique-se de ter o Java instalado (JDK 8 ou superior)
2. Compile os arquivos Java:
   ```
   javac Main.java BankAccount.java
   ```
3. Execute o programa:
   ```
   java Main
   ```

## Estrutura do Código

- `Main.java`: Classe principal com a interface de linha de comando
- `BankAccount.java`: Classe que implementa a lógica da conta bancária

## Exemplo de Uso

1. Crie uma conta informando nome, número da conta e depósito inicial
2. Use o menu para realizar operações:
    - Consultar saldo
    - Depositar valores
    - Sacar dinheiro
    - Pagar boletos
    - Verificar uso do cheque especial

## Requisitos

- Java 8 ou superior
- Terminal/console para interação

## Observações

- O sistema aceita valores com ponto ou vírgula como separador decimal
- Todas as operações são validadas para evitar valores negativos ou inválidos

## Licença

Este projeto está licenciado sob a licença MIT.