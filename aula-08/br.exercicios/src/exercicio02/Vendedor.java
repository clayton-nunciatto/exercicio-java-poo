package exercicio02;

class Vendedor extends Funcionario {
    private final double vendasMes;
    private final double percentualComissao;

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

