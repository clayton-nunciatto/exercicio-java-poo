package exercicio02;

public abstract class Funcionario {
    protected String nome;
    protected String matricula;
    protected double salarioBase;

    public Funcionario(String nome, String matricula, double salarioBase) {
        this.nome = nome;
        this.matricula = matricula;
        this.salarioBase = salarioBase;
    }

    public String getNome() {
        return nome;
    }

    public abstract double calcularSalario();

    @Override
    public String toString() {
        return String.format("%s (%s) - Salário: R$ %.2f", nome, matricula, calcularSalario());
    }
}