package exercicio05;

public class Video extends Midia implements Baixavel {
    private final String resolucao;
    private final double tamanhoMb;

    public Video(String titulo, int duracaoSegundos, String resolucao, double tamanhoMb) {
        super(titulo, duracaoSegundos);
        this.resolucao = resolucao;
        this.tamanhoMb = tamanhoMb;
    }

    @Override
    public void reproduzir() {
        System.out.printf("▶ Exibindo vídeo: %s [%s] (%ds)%n", titulo, resolucao, duracaoSegundos);
    }

    @Override
    public void baixar() {
        System.out.printf("⬇ Baixando vídeo '%s' [%s] (%.1f MB)...%n", titulo, resolucao, tamanhoMb);
    }

    @Override
    public double getTamanhoMb() {
        return tamanhoMb;
    }
}