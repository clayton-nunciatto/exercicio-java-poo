package biblioteca_persistente.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Usuario {
    private final String id;
    private final String nome;
    private final TipoUsuario tipo;
    private final List<ItemAcervo> itensEmMaos = new ArrayList<>();

    public Usuario(String id, String nome, TipoUsuario tipo) {
        if (id == null || id.isBlank() || nome == null || nome.isBlank() || tipo == null) {
            throw new IllegalArgumentException("Dados de usuário inválidos.");
        }
        this.id = id.trim();
        this.nome = nome.trim();
        this.tipo = tipo;
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
    public TipoUsuario getTipo() { return tipo; }

    public boolean podePegarMais() {
        return itensEmMaos.size() < tipo.getLimiteItens();
    }

    public void registrarRetirada(ItemAcervo item) {
        itensEmMaos.add(item);
    }

    public void registrarDevolucao(ItemAcervo item) {
        itensEmMaos.remove(item);
    }

    public String toCsv() {
        return String.join(";", id, nome, tipo.name());
    }

    public static Usuario fromCsv(String linha) {
        String[] c = linha.split(";", -1);
        if (c.length != 3) {
            throw new IllegalArgumentException("Linha de usuário inválida: " + linha);
        }
        return new Usuario(c[0].trim(), c[1].trim(), TipoUsuario.valueOf(c[2].trim()));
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