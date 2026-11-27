package exercicio04;

public class Veiculo {
    protected String marca;
    protected String modelo;
    protected int ano;
    protected double valor;

    public Veiculo(String marca, String modelo, int ano, double valor) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.valor = valor;
    }

    public double calcularIpva() {
        return valor * 0.04; // 4%
    }
}