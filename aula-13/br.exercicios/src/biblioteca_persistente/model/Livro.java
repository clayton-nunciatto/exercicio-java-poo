package biblioteca_persistente.model;

public class Livro extends ItemAcervo {
    private final String autor;
    private final int paginas;

    public Livro(String codigo, String titulo, int ano, String autor, int paginas) {
        this(codigo, titulo, ano, true, autor, paginas);
    }

    public Livro(String codigo, String titulo, int ano, boolean disponivel, String autor, int paginas) {
        super(codigo, titulo, ano, disponivel);
        this.autor = autor;
        this.paginas = paginas;
    }

    @Override
    public String descricao() {
        return String.format("%s, de %s (%d) - %d pág.", titulo, autor, ano, paginas);
    }

    @Override
    public String toCsv() {
        return String.join(";", "LIVRO", codigo, titulo,
                String.valueOf(ano), String.valueOf(disponivel), autor, String.valueOf(paginas));
    }
}
