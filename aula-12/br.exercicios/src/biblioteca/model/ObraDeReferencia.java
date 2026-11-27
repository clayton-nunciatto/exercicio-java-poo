package biblioteca.model;

public class ObraDeReferencia extends ItemAcervo {
    private String localConsulta;

    public ObraDeReferencia(String codigo, String titulo, int ano, String localConsulta) {
        super(codigo, titulo, ano);
        this.localConsulta = (localConsulta == null || localConsulta.isBlank())
                ? "Sala de Leitura"
                : localConsulta.trim();
    }

    public String getLocalConsulta() {
        return localConsulta;
    }

    @Override
    public String descricao() {
        return String.format("%s (%d) - Consulta local: %s", titulo, ano, localConsulta);
    }

    @Override
    public void emprestar() {
        throw new UnsupportedOperationException("Obra de referência não pode ser emprestada");
    }
}