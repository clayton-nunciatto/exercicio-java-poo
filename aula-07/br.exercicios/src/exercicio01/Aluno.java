package exercicio01;

public class Aluno extends Pessoa {
    private String matricula;
    private double[] notas = new double[3];

    public Aluno(String nome, String cpf, int idade, String matricula) {
        super(nome, cpf, idade);
        this.matricula = matricula;
    }

    public void setNotas(double n1, double n2, double n3) {
        this.notas[0] = n1;
        this.notas[1] = n2;
        this.notas[2] = n3;
    }

    public double calcularMedia() {
        double soma = 0;
        for (double n : notas) {
            soma += n;
        }
        return soma / notas.length;
    }

    @Override
    public String toString() {
        return super.toString() + " - Matrícula: " + matricula
                + " - Média: " + String.format("%.2f", calcularMedia());
    }
}