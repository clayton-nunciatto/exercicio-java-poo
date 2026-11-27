package biblioteca_persistente.app;

import biblioteca_persistente.model.Emprestimo;
import biblioteca_persistente.model.Livro;
import biblioteca_persistente.model.TipoUsuario;
import biblioteca_persistente.model.Usuario;
import biblioteca_persistente.service.BibliotecaService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BibliotecaService service = new BibliotecaService();
        service.carregarTudo();

        try (Scanner scanner = new Scanner(System.in)) {
            int opcao;
            do {
                System.out.println("""
                        
                        === BIBLIOTECA PERSISTENTE ===
                        1 - Cadastrar livro
                        2 - Cadastrar usuário
                        3 - Emprestar
                        4 - Devolver
                        5 - Listar acervo
                        0 - Sair""");
                System.out.print("Opção: ");

                try {
                    opcao = Integer.parseInt(scanner.nextLine().trim());
                    switch (opcao) {
                        case 1 -> {
                            System.out.print("Código: ");
                            String cod = scanner.nextLine();
                            System.out.print("Título: ");
                            String tit = scanner.nextLine();
                            System.out.print("Ano: ");
                            int ano = Integer.parseInt(scanner.nextLine().trim());
                            System.out.print("Autor: ");
                            String aut = scanner.nextLine();
                            System.out.print("Páginas: ");
                            int pag = Integer.parseInt(scanner.nextLine().trim());
                            service.cadastrarItem(new Livro(cod, tit, ano, aut, pag));
                            System.out.println("Livro salvo!");
                        }
                        case 2 -> {
                            System.out.print("ID: ");
                            String id = scanner.nextLine();
                            System.out.print("Nome: ");
                            String nome = scanner.nextLine();
                            System.out.print("Tipo (ALUNO, PROFESSOR, VISITANTE): ");
                            TipoUsuario tipo = TipoUsuario.valueOf(scanner.nextLine().trim().toUpperCase());
                            service.cadastrarUsuario(new Usuario(id, nome, tipo));
                            System.out.println("Usuário salvo!");
                        }
                        case 3 -> {
                            System.out.print("Código do item: ");
                            String cod = scanner.nextLine();
                            System.out.print("ID do usuário: ");
                            String id = scanner.nextLine();
                            Emprestimo emp = service.emprestar(cod, id);
                            System.out.println("Empréstimo salvo! Previsto: " + emp.getDataPrevista());
                        }
                        case 4 -> {
                            System.out.print("Código do item: ");
                            String cod = scanner.nextLine();
                            double multa = service.devolver(cod);
                            System.out.printf("Devolução salva! Multa: R$ %.2f%n", multa);
                        }
                        case 5 -> service.listarAcervo().forEach(System.out::println);
                        case 0 -> System.out.println("Encerrando.");
                        default -> System.out.println("Opção inválida.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Entrada numérica inválida.");
                    opcao = -1;
                } catch (RuntimeException e) {
                    System.out.println("⚠️ " + e.getMessage());
                    opcao = -1;
                }
            } while (opcao != 0);
        }
    }
}