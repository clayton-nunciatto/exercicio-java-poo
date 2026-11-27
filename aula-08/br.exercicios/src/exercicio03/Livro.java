package exercicio03;

public class Livro implements Emprestavel {
    private final String titulo;
    private boolean disponivel = true;
    private String comQuem;

    public Livro(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public void emprestar(String responsavel) {
        if (!disponivel) {
            System.out.println("Livro '" + titulo + "' já está emprestado para " + comQuem);
            return;
        }
        this.disponivel = false;
        this.comQuem = responsavel;
        System.out.println("Livro '" + titulo + "' emprestado para " + responsavel);
    }

    @Override
    public void devolver() {
        this.disponivel = true;
        this.comQuem = null;
    }

    @Override
    public boolean estaDisponivel() {
        return disponivel;
    }
}
