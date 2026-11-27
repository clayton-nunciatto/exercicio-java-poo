package exercicio01;

public class Geometria {
    public static void main(String[] args) {
        Forma[] formas = {
            new Circulo(3.0),
            new Retangulo(4.0, 5.0),
            new Triangulo(6.0, 4.0, 6.0, 5.0, 5.0)
        };

        double somaAreas = 0.0;
        for (Forma forma : formas) {
            System.out.printf("%s -> Área: %.2f%n", forma.getClass().getSimpleName(), forma.calcularArea());
            somaAreas += forma.calcularArea();
        }

        System.out.printf("Soma total das áreas: %.2f%n", somaAreas);
    }
}