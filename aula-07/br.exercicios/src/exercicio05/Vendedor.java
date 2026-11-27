package exercicio05;

public class Vendedor extends Funcionario {
    private double vendasMes;
    private double percentualComissao; // ex.: 0.05 para 5%

    public Vendedor(String nome, String matricula, double salarioBase,
                    double vendasMes, double percentualComissao) {
        super(nome, matricula, salarioBase);
        this.vendasMes = vendasMes;
        this.percentualComissao = percentualComissao;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (vendasMes * percentualComissao);
    }
}