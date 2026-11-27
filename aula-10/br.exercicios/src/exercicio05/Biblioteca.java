package exercicio05;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Biblioteca {

    private static final int LIMITE_POR_USUARIO = 3;

    static class Livro {
        private final String titulo;
        private boolean disponivel = true;

        public Livro(String titulo) {
            this.titulo = titulo;
        }

        public String getTitulo() {
            return titulo;
        }

        public boolean isDisponivel() {
            return disponivel;
        }

        public void setDisponivel(boolean disponivel) {
            this.disponivel = disponivel;
        }
    }

    private final Map<String, Livro> acervo = new HashMap<>();
    private final Map<String, List<Livro>> emprestimosPorUsuario = new HashMap<>();

    public Biblioteca() {
        adicionarLivro("Domain-Driven Design");
        adicionarLivro("Java Efetivo");
        adicionarLivro("Arquitetura Limpa");
        adicionarLivro("Engenharia de Software");
        adicionarLivro("Redes de Computadores");
    }

    private void adicionarLivro(String titulo) {
        acervo.put(titulo.toLowerCase(), new Livro(titulo));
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
        if (!livro.isDisponivel()) {
            throw new LivroIndisponivelException(livro.getTitulo());
        }

        String chaveUsuario = usuario.trim().toLowerCase();
        List<Livro> livrosDoUsuario = emprestimosPorUsuario.computeIfAbsent(chaveUsuario, k -> new ArrayList<>());
        if (livrosDoUsuario.size() >= LIMITE_POR_USUARIO) {
            throw new LimiteDeEmprestimosException(usuario.trim(), LIMITE_POR_USUARIO);
        }

        livro.setDisponivel(false);
        livrosDoUsuario.add(livro);
    }

    public void devolver(String titulo, String usuario) {
        if (usuario == null || usuario.isBlank() || titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Usuário e título são obrigatórios.");
        }

        String chaveUsuario = usuario.trim().toLowerCase();
        List<Livro> livrosDoUsuario = emprestimosPorUsuario.get(chaveUsuario);
        Livro livro = acervo.get(titulo.trim().toLowerCase());

        if (livro == null) {
            throw new LivroNaoEncontradoException(titulo.trim());
        }
        if (livrosDoUsuario == null || !livrosDoUsuario.remove(livro)) {
            throw new IllegalStateException("Este livro não consta nos empréstimos ativos de " + usuario.trim() + ".");
        }

        livro.setDisponivel(true);
    }

    public void listarAcervo() {
        System.out.println("\n=== Acervo ===");
        for (Livro livro : acervo.values()) {
            String status = livro.isDisponivel() ? "Disponível" : "Emprestado";
            System.out.println("- " + livro.getTitulo() + " [" + status + "]");
        }
    }

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        try (Scanner sc = new Scanner(System.in)) {
            int opcao = -1;
            do {
                System.out.println("\n=== Sistema da Biblioteca ===");
                System.out.println("1 - Listar acervo");
                System.out.println("2 - Realizar empréstimo");
                System.out.println("3 - Devolver livro");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");

                try {
                    String entrada = sc.nextLine().trim();
                    opcao = Integer.parseInt(entrada);

                    switch (opcao) {
                        case 1 -> biblioteca.listarAcervo();
                        case 2 -> {
                            System.out.print("Usuário: ");
                            String usuario = sc.nextLine();
                            System.out.print("Título do livro: ");
                            String titulo = sc.nextLine();
                            biblioteca.emprestar(titulo, usuario);
                            System.out.println("Empréstimo registrado com sucesso!");
                        }
                        case 3 -> {
                            System.out.print("Usuário: ");
                            String usuario = sc.nextLine();
                            System.out.print("Título do livro: ");
                            String titulo = sc.nextLine();
                            biblioteca.devolver(titulo, usuario);
                            System.out.println("Devolução registrada com sucesso!");
                        }
                        case 0 -> System.out.println("Saindo do sistema...");
                        default -> System.out.println("Opção inválida. Escolha entre 0 e 3.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida: digite um número inteiro para a opção.");
                } catch (LivroNaoEncontradoException
                         | LivroIndisponivelException
                         | LimiteDeEmprestimosException
                         | IllegalArgumentException
                         | IllegalStateException e) {
                    System.out.println("Operação não realizada: " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("Erro inesperado ao processar operação: " + e.getMessage());
                }
            } while (opcao != 0);
        }
    }
}