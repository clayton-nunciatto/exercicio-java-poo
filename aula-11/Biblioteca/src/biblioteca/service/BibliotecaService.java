package biblioteca.service;

import biblioteca.model.LimiteDeEmprestimosException;
import biblioteca.model.Livro;
import biblioteca.model.LivroIndisponivelException;
import biblioteca.model.LivroNaoEncontradoException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BibliotecaService {
    private static final int LIMITE_POR_USUARIO = 3;

    private final Map<String, Livro> acervo = new HashMap<>();
    private final Map<String, List<Livro>> emprestimosPorUsuario = new HashMap<>();

    public BibliotecaService() {
        cadastrarLivro("Domain-Driven Design");
        cadastrarLivro("Java Efetivo");
        cadastrarLivro("Arquitetura Limpa");
        cadastrarLivro("Engenharia de Software");
        cadastrarLivro("Redes de Computadores");
    }

    public void cadastrarLivro(String titulo) {
        Livro livro = new Livro(titulo);
        acervo.put(livro.getTitulo().toLowerCase(), livro);
    }

    public List<Livro> listarAcervo() {
        return new ArrayList<>(acervo.values());
    }

    public void emprestar(String titulo, String usuario) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("Nome do usuário não pode ser vazio.");
        }
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título do livro não pode ser vazio.");
        }

        Livro livro = acervo.get(titulo.trim().toLowerCase());
        if (livro == null) {
            throw new LivroNaoEncontradoException(titulo.trim());
        }

        String chaveUsuario = usuario.trim().toLowerCase();
        List<Livro> livrosDoUsuario = emprestimosPorUsuario
                .computeIfAbsent(chaveUsuario, k -> new ArrayList<>());

        if (livrosDoUsuario.size() >= LIMITE_POR_USUARIO) {
            throw new LimiteDeEmprestimosException(usuario.trim(), LIMITE_POR_USUARIO);
        }

        livro.emprestar();
        livrosDoUsuario.add(livro);
    }

    public void devolver(String titulo, String usuario) {
        if (usuario == null || usuario.isBlank() || titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Usuário e título são obrigatórios.");
        }

        Livro livro = acervo.get(titulo.trim().toLowerCase());
        if (livro == null) {
            throw new LivroNaoEncontradoException(titulo.trim());
        }

        String chaveUsuario = usuario.trim().toLowerCase();
        List<Livro> livrosDoUsuario = emprestimosPorUsuario.get(chaveUsuario);
        if (livrosDoUsuario == null || !livrosDoUsuario.remove(livro)) {
            throw new IllegalStateException(
                    "Livro não consta nos empréstimos ativos de " + usuario.trim() + ".");
        }

        livro.devolver();
    }
}