package biblioteca.app;

import biblioteca.model.LimiteDeEmprestimosException;
import biblioteca.model.Livro;
import biblioteca.model.LivroIndisponivelException;
import biblioteca.model.LivroNaoEncontradoException;
import biblioteca.service.BibliotecaService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BibliotecaService service = new BibliotecaService();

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
                    opcao = Integer.parseInt(sc.nextLine().trim());

                    switch (opcao) {
                        case 1 -> {
                            System.out.println("\n--- Acervo ---");
                            for (Livro livro : service.listarAcervo()) {
                                System.out.println("- " + livro);
                            }
                        }
                        case 2 -> {
                            System.out.print("Usuário: ");
                            String usuario = sc.nextLine();
                            System.out.print("Título do livro: ");
                            String titulo = sc.nextLine();
                            service.emprestar(titulo, usuario);
                            System.out.println("Empréstimo realizado com sucesso!");
                        }
                        case 3 -> {
                            System.out.print("Usuário: ");
                            String usuario = sc.nextLine();
                            System.out.print("Título do livro: ");
                            String titulo = sc.nextLine();
                            service.devolver(titulo, usuario);
                            System.out.println("Devolução realizada com sucesso!");
                        }
                        case 0 -> System.out.println("Encerrando sistema.");
                        default -> System.out.println("Opção inválida.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Digite um número inteiro válido para a opção.");
                } catch (LivroNaoEncontradoException
                         | LivroIndisponivelException
                         | LimiteDeEmprestimosException
                         | IllegalArgumentException
                         | IllegalStateException e) {
                    System.out.println("Aviso: " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("Erro inesperado: " + e.getMessage());
                }
            } while (opcao != 0);
        }
    }
}