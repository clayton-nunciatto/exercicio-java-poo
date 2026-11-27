package exercicio02;

public class Caixa {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("Clayton", 400.0);

        executarSaque(conta, -30.0);  // IllegalArgumentException
        executarSaque(conta, 750.0);  // IllegalStateException
        executarSaque(conta, 150.0);  // Válido

        System.out.println("Estado final: " + conta);
        System.out.println("Programa continua em execução após as falhas.");
    }

    private static void executarSaque(ContaBancaria conta, double valor) {
        try {
            conta.sacar(valor);
            System.out.printf("Saque de R$ %.2f concluído. Novo saldo: R$ %.2f%n",
                    valor, conta.getSaldo());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Falha na operação: " + e.getMessage());
        }
    }
}
