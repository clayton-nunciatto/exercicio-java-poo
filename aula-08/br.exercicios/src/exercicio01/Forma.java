package exercicio01;

public abstract class Forma {
    public abstract double calcularArea();

    public abstract double calcularPerimetro();

    @Override
    public String toString() {
        return String.format("%s | Área: %.2f | Perímetro: %.2f",
                getClass().getSimpleName(), calcularArea(), calcularPerimetro());
    }
}