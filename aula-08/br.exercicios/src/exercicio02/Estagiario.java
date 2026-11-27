package exercicio02;

class Estagiario extends Funcionario {
    public Estagiario(String nome, String matricula, double bolsaFixa) {
        super(nome, matricula, bolsaFixa);
    }

    @Override
    public double calcularSalario() {
        return salarioBase;
    }
}