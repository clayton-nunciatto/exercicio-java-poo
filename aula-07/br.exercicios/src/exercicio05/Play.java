package exercicio05;

public class Play {

	public static void main(String[] args) {
        Funcionario[] equipe = {
            new Gerente("Marcos", "G-01", 6000.0, 800.0),
            new Vendedor("Carla", "V-02", 2500.0, 40000.0, 0.05),
            new Estagiario("Diego", "E-03", 1500.0)
        };

        double totalFolha = 0;
        for (Funcionario f : equipe) {
            System.out.println(f);
            totalFolha += f.calcularSalario();
        }

        System.out.printf("Total da folha de pagamento: R$ %.2f%n", totalFolha);
    }
}
