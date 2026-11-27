package biblioteca.model;

public class Revista extends ItemAcervo {
    private int edicao;

    public Revista(String codigo, String titulo, int ano, int edicao) {
        super(codigo, titulo, ano);
        if (edicao <= 0) {
            throw new IllegalArgumentException("Edição da revista deve ser positiva.");
        }
        this.edicao = edicao;
    }

    public int getEdicao() {
        return edicao;
    }

    @Override
    public String descricao() {
        return String.format("%s, edição %d (%d)", titulo, edicao, ano);
    }
}