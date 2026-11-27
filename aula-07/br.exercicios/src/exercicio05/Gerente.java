package exercicio05;

public class Gerente extends Funcionario {
    private double auxilioFixo;

    public Gerente(String nome, String matricula, double salarioBase, double auxilioFixo) {
        super(nome, matricula, salarioBase);
        this.auxilioFixo = auxilioFixo;
    }

    @Override
    public double calcularSalario() {
        return (salarioBase * 1.20) + auxilioFixo; // bônus de 20% + auxílio fixo
    }
}