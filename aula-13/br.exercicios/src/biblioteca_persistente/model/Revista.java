package biblioteca_persistente.model;

public class Revista extends ItemAcervo {
    private final int edicao;

    public Revista(String codigo, String titulo, int ano, int edicao) {
        this(codigo, titulo, ano, true, edicao);
    }

    public Revista(String codigo, String titulo, int ano, boolean disponivel, int edicao) {
        super(codigo, titulo, ano, disponivel);
        this.edicao = edicao;
    }

    @Override
    public String descricao() {
        return String.format("%s, ed. %d (%d)", titulo, edicao, ano);
    }

    @Override
    public String toCsv() {
        return String.join(";", "REVISTA", codigo, titulo,
                String.valueOf(ano), String.valueOf(disponivel), String.valueOf(edicao));
    }
}