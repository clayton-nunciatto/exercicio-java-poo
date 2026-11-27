package exercicio05;

public abstract class Midia {
    protected String titulo;
    protected int duracaoSegundos;

    public Midia(String titulo, int duracaoSegundos) {
        this.titulo = titulo;
        this.duracaoSegundos = duracaoSegundos;
    }

    public String getTitulo() {
        return titulo;
    }

    public abstract void reproduzir();
}