package exercicio02;

public class FolhaPagamento {
    public static void main(String[] args) {
        Funcionario[] funcionarios = {
            new Gerente("Ana", "G-101", 6000.0, 800.0),
            new Vendedor("Bruno", "V-202", 2500.0, 35000.0, 0.05),
            new Estagiario("Carla", "E-303", 1400.0)
        };

        double totalFolha = 0.0;

        System.out.println("=== Folha de Pagamento ===");
        for (Funcionario f : funcionarios) {
            System.out.println(f);
            totalFolha += f.calcularSalario();
        }

        System.out.printf("%nTotal geral da folha: R$ %.2f%n", totalFolha);
    }
}