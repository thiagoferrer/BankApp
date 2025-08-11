public class BankAccount {
    private final String owner;
    private final String accountNumber;
    private double balance; // saldo atual (pode ficar negativo quando usar cheque especial)
    private final double overdraftLimit; // limite do cheque especial (valor absoluto)

    public BankAccount(String owner, String accountNumber, double initialDeposit) {
        this.owner = owner;
        this.accountNumber = accountNumber;
        this.balance = initialDeposit;
        // Regra: se depósito inicial <= 500 => cheque especial R$50, caso contrário 50% do depósito inicial
        if (initialDeposit <= 500.0) {
            this.overdraftLimit = 50.0;
        } else {
            this.overdraftLimit = initialDeposit * 0.5;
        }
    }

    public String getOwner() {
        return owner;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    // Quanto do cheque especial está sendo usado agora (valor positivo)
    public double getOverdraftUsed() {
        return Math.max(0.0, -balance); // se saldo negativo, é o valor usado
    }

    // Quanto falta do cheque especial (disponível)
    public double getOverdraftAvailable() {
        return Math.max(0.0, overdraftLimit - getOverdraftUsed());
    }

    public boolean isUsingOverdraft() {
        return getOverdraftUsed() > 0.0;
    }

    // Depositar dinheiro: aumenta o saldo. Se limpar o cheque especial, o uso zera naturalmente.
    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        return true;
    }

    // Sacar / pagar boleto (reutilizamos a mesma lógica de saque)
    // Retorna true se operação bem-sucedida. Mensagens de erro são geradas pelo chamador.
    public boolean withdraw(double amount) {
        if (amount <= 0) return false;

        double positiveAvailable = Math.max(0.0, balance); // parte positiva do saldo
        double previousUsed = getOverdraftUsed(); // quanto já estava usado antes deste saque
        double additionalNeeded = Math.max(0.0, amount - positiveAvailable); // parte que precisa do cheque especial

        if (additionalNeeded == 0.0) {
            // posso sacar só com o saldo
            balance -= amount;
            return true;
        } else {
            // haverá uso de cheque especial nesta operação
            double fee = additionalNeeded * 0.20; // taxa de 20% sobre o valor adicional usado (regra escolhida)
            double finalOverdraftUsed = previousUsed + additionalNeeded + fee;

            if (finalOverdraftUsed <= overdraftLimit + 1e-9) {
                // pode usar: aplicar saque e taxa
                balance -= amount; // aplica o saque
                balance -= fee;    // aplica a taxa imediatamente
                return true;
            } else {
                // não há limite suficiente (considerando a taxa), operação negada
                return false;
            }
        }
    }

    // pagar boleto usa a mesma lógica do saque
    public boolean payBill(double amount) {
        return withdraw(amount);
    }

    // Exibe resumo (auxiliar)
    public String getSummary() {
        return String.format("Titular: %s | Conta: %s\nSaldo atual: R$ %.2f\nCheque especial (limite): R$ %.2f\nCheque usado: R$ %.2f\nCheque disponível: R$ %.2f",
                owner, accountNumber, balance, overdraftLimit, getOverdraftUsed(), getOverdraftAvailable());
    }
}
