package biblioteca.model;

public class Livro {
    private final String titulo;
    private boolean disponivel = true;

    public Livro(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título do livro é obrigatório.");
        }
        this.titulo = titulo.trim();
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void emprestar() {
        if (!disponivel) {
            throw new LivroIndisponivelException(titulo);
        }
        this.disponivel = false;
    }

    public void devolver() {
        this.disponivel = true;
    }

    @Override
    public String toString() {
        return titulo + " [" + (disponivel ? "Disponível" : "Emprestado") + "]";
    }
}