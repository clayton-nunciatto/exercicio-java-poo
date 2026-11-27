package biblioteca.model;

public class Livro extends ItemAcervo {
    private String autor;
    private int paginas;

    public Livro(String codigo, String titulo, int ano, String autor, int paginas) {
        super(codigo, titulo, ano);
        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("Autor do livro é obrigatório.");
        }
        if (paginas <= 0) {
            throw new IllegalArgumentException("Número de páginas deve ser positivo.");
        }
        this.autor = autor.trim();
        this.paginas = paginas;
    }

    public String getAutor() {
        return autor;
    }

    public int getPaginas() {
        return paginas;
    }

    @Override
    public String descricao() {
        return String.format("%s, de %s (%d) - %d páginas", titulo, autor, ano, paginas);
    }
}