package exercicio01;

public class Professor extends Pessoa {
    private double salario;

    public Professor(String nome, String cpf, int idade, double salario) {
        super(nome, cpf, idade);
        this.salario = salario;
    }

    public double calcularSalarioAnual() {
        return salario * 13;
    }

    @Override
    public String toString() {
        return super.toString() + " - Salário mensal: R$ " + String.format("%.2f", salario)
                + " - Anual (13º): R$ " + String.format("%.2f", calcularSalarioAnual());
    }
}