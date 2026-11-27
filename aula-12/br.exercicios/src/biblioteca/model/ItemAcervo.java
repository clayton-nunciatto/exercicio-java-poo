package biblioteca.model;

import java.util.Objects;

public abstract class ItemAcervo implements Emprestavel {
    protected String codigo;
    protected String titulo;
    protected int ano;
    protected boolean disponivel = true;

    public ItemAcervo(String codigo, String titulo, int ano) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Código do item é obrigatório.");
        }
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título do item é obrigatório.");
        }
        this.codigo = codigo.trim();
        this.titulo = titulo.trim();
        this.ano = ano;
    }

    public abstract String descricao();

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAno() {
        return ano;
    }

    @Override
    public boolean estaDisponivel() {
        return disponivel;
    }

    @Override
    public void emprestar() {
        this.disponivel = false;
    }

    @Override
    public void devolver() {
        this.disponivel = true;
    }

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
