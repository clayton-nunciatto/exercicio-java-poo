package biblioteca_persistente.model;

public class ObraDeReferencia extends ItemAcervo {
    private final String local;

    public ObraDeReferencia(String codigo, String titulo, int ano, String local) {
        this(codigo, titulo, ano, true, local);
    }

    public ObraDeReferencia(String codigo, String titulo, int ano, boolean disponivel, String local) {
        super(codigo, titulo, ano, disponivel);
        this.local = local;
    }

    @Override
    public String descricao() {
        return String.format("%s (%d) [Consulta local: %s]", titulo, ano, local);
    }

    @Override
    public void emprestar() {
        throw new UnsupportedOperationException("Obra de referência não pode ser emprestada.");
    }

    @Override
    public String toCsv() {
        return String.join(";", "REFERENCIA", codigo, titulo,
                String.valueOf(ano), String.valueOf(disponivel), local);
    }