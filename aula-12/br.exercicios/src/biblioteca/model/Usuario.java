package biblioteca.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Usuario {
    private final String id;
    private String nome;
    private TipoUsuario tipo;
    private final List<ItemAcervo> itensEmMaos = new ArrayList<>();

    public Usuario(String id, String nome, TipoUsuario tipo) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID do usuário é obrigatório.");
        }
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do usuário é obrigatório.");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de usuário é obrigatório.");
        }
        this.id = id.trim();
        this.nome = nome.trim();
        this.tipo = tipo;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public TipoUsuario getTipo() {
        return tipo;
    }

    public List<ItemAcervo> getItensEmMaos() {
        return new ArrayList<>(itensEmMaos);
    }

    public boolean podePegarMais() {
        return itensEmMaos.size() < tipo.getLimiteItens();
    }

    public void registrarRetirada(ItemAcervo item) {
        itensEmMaos.add(item);
    }

    public void registrarDevolucao(ItemAcervo item) {
        itensEmMaos.remove(item);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario outro)) return false;
        return Objects.equals(id.toUpperCase(), outro.id.toUpperCase());
    }

    @Override
    public int hashCode() {
        return Objects.hash(id.toUpperCase());
    }

    @Override
    public String toString() {
        return String.format("%s [%s] (%s) - Em mãos: %d/%d",
                nome, id, tipo, itensEmMaos.size(), tipo.getLimiteItens());
    }
}