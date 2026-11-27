package exercicio03;

import java.util.Scanner;

public class Banco {
    public static void main(String[] args) {
        Conta conta = new Conta("Ana", 300.0);

        try (Scanner sc = new Scanner(System.in)) {
            int opcao;
            do {
                System.out.println("\n=== Banco - Conta de " + conta.getTitular() + " ===");
                System.out.printf("Saldo atual: R$ %.2f%n", conta.getSaldo());
                System.out.println("1 - Simular 3 saques (válido, negativo, acima do saldo)");
                System.out.println("2 - Sacar valor avulso");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");

                opcao = lerOpcao(sc);

                switch (opcao) {
                    case 1 -> {
                        tentarSaque(conta, 100.0); // válido
                        tentarSaque(conta, -20.0); // negativo
                        tentarSaque(conta, 500.0); // maior que o saldo
                    }
                    case 2 -> {
                        System.out.print("Valor do saque: ");
                        double valor = lerDouble(sc);
                        tentarSaque(conta, valor);
                    }
                    case 0 -> System.out.println("Encerrando atendimento.");
                    default -> System.out.println("Opção inválida.");
                }
            } while (opcao != 0);
        }
    }

    private static void tentarSaque(Conta conta, double valor) {
        try {
            conta.sacar(valor);
            System.out.printf("Saque de R$ %.2f realizado. Saldo: R$ %.2f%n",
                    valor, conta.getSaldo());
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
            System.out.printf("Faltam R$ %.2f para completar esse saque.%n", e.getFalta());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro de argumento: " + e.getMessage());
        }
    }

    private static int lerOpcao(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static double lerDouble(Scanner sc) {
        try {
            return Double.parseDouble(sc.nextLine().trim().replace(",", "."));
        } catch (NumberFormatException e) {
            return -1.0;
        }
    }
}