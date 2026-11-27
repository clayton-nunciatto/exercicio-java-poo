package exercicio01;

public class Triangulo extends Forma {
    private final double base;
    private final double altura;
    private final double ladoA;
    private final double ladoB;
    private final double ladoC;

    public Triangulo(double base, double altura, double ladoA, double ladoB, double ladoC) {
        if (base <= 0 || altura <= 0 || ladoA <= 0 || ladoB <= 0 || ladoC <= 0) {
            throw new IllegalArgumentException("Dimensões do triângulo devem ser positivas.");
        }
        this.base = base;
        this.altura = altura;
        this.ladoA = ladoA;
        this.ladoB = ladoB;
        this.ladoC = ladoC;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2.0;
    }

    @Override
    public double calcularPerimetro() {
        return ladoA + ladoB + ladoC;
    }
}
