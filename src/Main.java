import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    private static double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().replace(",", ".");
            try {
                double v = Double.parseDouble(line);
                if (v < 0) {
                    System.out.println("Por favor, informe um valor não-negativo.");
                } else {
                    return v;
                }
            } catch (NumberFormatException ex) {
                System.out.println("Entrada inválida. Digite um número (ex: 1000.50).");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Bem-vindo ao Banco Simples ===");
        System.out.print("Informe o nome do titular: ");
        String name = scanner.nextLine().trim();
        System.out.print("Informe o número da conta: ");
        String acc = scanner.nextLine().trim();
        double initial = readPositiveDouble("Informe o depósito inicial (ex: 500.00): R$ ");

        BankAccount account = new BankAccount(name, acc, initial);
        System.out.println("\nConta criada com sucesso!");
        System.out.println(account.getSummary());
        System.out.println("---------------------------------------------------");

        boolean running = true;
        while (running) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Consultar cheque especial");
            System.out.println("3 - Depositar dinheiro");
            System.out.println("4 - Sacar dinheiro");
            System.out.println("5 - Pagar um boleto");
            System.out.println("6 - Verificar se está usando cheque especial");
            System.out.println("7 - Mostrar resumo da conta");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            String opt = scanner.nextLine().trim();

            switch (opt) {
                case "1":
                    System.out.printf("Saldo atual: R$ %.2f\n", account.getBalance());
                    break;
                case "2":
                    System.out.printf("Limite do cheque especial: R$ %.2f\n", account.getOverdraftLimit());
                    System.out.printf("Cheque especial usado: R$ %.2f\n", account.getOverdraftUsed());
                    System.out.printf("Cheque especial disponível: R$ %.2f\n", account.getOverdraftAvailable());
                    break;
                case "3":
                    double dep = readPositiveDouble("Valor a depositar: R$ ");
                    boolean depOk = account.deposit(dep);
                    if (depOk) {
                        System.out.printf("Depósito realizado. Novo saldo: R$ %.2f\n", account.getBalance());
                    } else {
                        System.out.println("Depósito inválido.");
                    }
                    break;
                case "4":
                    double sac = readPositiveDouble("Valor a sacar: R$ ");
                    boolean sacOk = account.withdraw(sac);
                    if (sacOk) {
                        System.out.printf("Saque realizado. Novo saldo: R$ %.2f\n", account.getBalance());
                        if (account.isUsingOverdraft()) {
                            System.out.printf("ATENÇÃO: Está usando cheque especial. Valor usado: R$ %.2f\n", account.getOverdraftUsed());
                        }
                    } else {
                        System.out.println("Saque negado. Saldo + limite do cheque especial insuficiente (considerando a taxa de 20%).");
                    }
                    break;
                case "5":
                    double val = readPositiveDouble("Valor do boleto a pagar: R$ ");
                    boolean payOk = account.payBill(val);
                    if (payOk) {
                        System.out.printf("Boleto pago. Novo saldo: R$ %.2f\n", account.getBalance());
                        if (account.isUsingOverdraft()) {
                            System.out.printf("ATENÇÃO: Está usando cheque especial. Valor usado: R$ %.2f\n", account.getOverdraftUsed());
                        }
                    } else {
                        System.out.println("Pagamento negado. Saldo + limite do cheque especial insuficiente (considerando a taxa de 20%).");
                    }
                    break;
                case "6":
                    if (account.isUsingOverdraft()) {
                        System.out.printf("Sim — usando cheque especial. Valor usado: R$ %.2f\n", account.getOverdraftUsed());
                    } else {
                        System.out.println("Não — conta não está usando cheque especial no momento.");
                    }
                    break;
                case "7":
                    System.out.println(account.getSummary());
                    break;
                case "0":
                    running = false;
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }

        scanner.close();
    }
}
