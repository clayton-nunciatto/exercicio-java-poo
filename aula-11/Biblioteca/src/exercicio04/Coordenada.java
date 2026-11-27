package exercicio04;

public record Coordenada(double latitude, double longitude) {
    public Coordenada {
        if (latitude < -90.0 || latitude > 90.0) {
            throw new IllegalArgumentException("Latitude deve estar entre -90 e 90.");
        }
        if (longitude < -180.0 || longitude > 180.0) {
            throw new IllegalArgumentException("Longitude deve estar entre -180 e 180.");
        }
    }
}