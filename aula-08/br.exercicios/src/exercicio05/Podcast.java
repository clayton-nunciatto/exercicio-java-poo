package exercicio05;

public class Podcast extends Midia {
    private final int episodio;

    public Podcast(String titulo, int duracaoSegundos, int episodio) {
        super(titulo, duracaoSegundos);
        this.episodio = episodio;
    }

    @Override
    public void reproduzir() {
        System.out.printf("🎙 Reproduzindo podcast: %s - Ep. %d (%ds)%n",
                titulo, episodio, duracaoSegundos);
    }
}