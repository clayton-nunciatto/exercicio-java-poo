package exercicio05;

public class Estagiario extends Funcionario {
    public Estagiario(String nome, String matricula, double bolsaFixa) {
        super(nome, matricula, bolsaFixa);
    }

    @Override
    public double calcularSalario() {
        return salarioBase; // bolsa fixa, sem 13º / regras extras
    }

    
}
