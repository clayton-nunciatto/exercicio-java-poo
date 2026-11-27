package exercicio05;

public class LivroNaoEncontradoException extends RuntimeException {
    public LivroNaoEncontradoException(String titulo) {
        super("Livro não encontrado no acervo: '" + titulo + "'.");
    }
}