package exercicio05;

public class Musica extends Midia implements Baixavel {
    private final String artista;
    private final double tamanhoMb;

    public Musica(String titulo, int duracaoSegundos, String artista, double tamanhoMb) {
        super(titulo, duracaoSegundos);
        this.artista = artista;
        this.tamanhoMb = tamanhoMb;
    }

    @Override
    public void reproduzir() {
        System.out.printf("♪ Tocando música: %s - %s (%ds)%n", titulo, artista, duracaoSegundos);
    }

    @Override
    public void baixar() {
        System.out.printf("⬇ Baixando música '%s' (%.1f MB)...%n", titulo, tamanhoMb);
    }

    @Override
    public double getTamanhoMb() {
        return tamanhoMb;
    }
}