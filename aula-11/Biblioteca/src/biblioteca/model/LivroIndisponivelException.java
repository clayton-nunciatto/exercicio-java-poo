package biblioteca.model;

public class LivroIndisponivelException extends RuntimeException {
    public LivroIndisponivelException(String titulo) {
        super("Livro já está emprestado no momento: '" + titulo + "'.");
    }
}
