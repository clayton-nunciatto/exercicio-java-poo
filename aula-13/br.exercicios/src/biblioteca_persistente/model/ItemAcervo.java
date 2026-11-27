package biblioteca_persistente.model;

import java.util.Objects;

public abstract class ItemAcervo {
    protected final String codigo;
    protected final String titulo;
    protected final int ano;
    protected boolean disponivel;

    protected ItemAcervo(String codigo, String titulo, int ano, boolean disponivel) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Código obrigatório.");
        }
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título obrigatório.");
        }
        this.codigo = codigo.trim();
        this.titulo = titulo.trim();
        this.ano = ano;
        this.disponivel = disponivel;
    }

    public abstract String descricao();

    public abstract String toCsv();

    public static ItemAcervo fromCsv(String linha) {
        String[] c = linha.split(";", -1);
        if (c.length < 5) {
            throw new IllegalArgumentException("Linha de item inválida: " + linha);
        }
        String tipo = c[0].trim();
        String codigo = c[1].trim();
        String titulo = c[2].trim();
        int ano = Integer.parseInt(c[3].trim());
        boolean disponivel = Boolean.parseBoolean(c[4].trim());

        return switch (tipo) {
            case "LIVRO" -> {
                if (c.length != 7) throw new IllegalArgumentException("Livro inválido: " + linha);
                yield new Livro(codigo, titulo, ano, disponivel, c[5].trim(), Integer.parseInt(c[6].trim()));
            }
            case "REVISTA" -> {
                if (c.length != 6) throw new IllegalArgumentException("Revista inválida: " + linha);
                yield new Revista(codigo, titulo, ano, disponivel, Integer.parseInt(c[5].trim()));
            }
            case "REFERENCIA" -> {
                if (c.length != 6) throw new IllegalArgumentException("Referência inválida: " + linha);
                yield new ObraDeReferencia(codigo, titulo, ano, disponivel, c[5].trim());
            }
            default -> throw new IllegalArgumentException("Tipo de item desconhecido: " + tipo);
        };
    }

    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public int getAno() { return ano; }
    public boolean estaDisponivel() { return disponivel; }

    public void emprestar() { this.disponivel = false; }
    public void devolver() { this.disponivel = true; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ItemAcervo outro)) return false;
        return Objects.equals(codigo.toUpperCase(), outro.codigo.toUpperCase());
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo.toUpperCase());
    }

    @Override
    public String toString() {
        return String.format("[%s] %s %s", codigo, descricao(),
                disponivel ? "✅ disponível" : "❌ emprestado");
    }
}