package biblioteca.app;

import biblioteca.model.Emprestimo;
import biblioteca.model.ItemAcervo;
import biblioteca.model.Livro;
import biblioteca.model.ObraDeReferencia;
import biblioteca.model.Revista;
import biblioteca.model.TipoUsuario;
import biblioteca.model.Usuario;
import biblioteca.service.BibliotecaService;
import biblioteca.service.excecoes.ItemIndisponivelException;
import biblioteca.service.excecoes.ItemNaoEncontradoException;
import biblioteca.service.excecoes.LimiteExcedidoException;
import biblioteca.service.excecoes.UsuarioNaoEncontradoException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final BibliotecaService service = new BibliotecaService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        carregarDadosDeTeste();

        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Opção: ");
            executar(opcao);
        } while (opcao != 0);

        System.out.println("Até logo!");
        scanner.close();
    }

    private static void carregarDadosDeTeste() {
        service.cadastrarItem(new Livro("L01", "Java Efetivo", 2018, "Joshua Bloch", 452));
        service.cadastrarItem(new Revista("R01", "Revista Ciência Hoje", 2025, 380));
        service.cadastrarItem(new ObraDeReferencia("REF01", "Enciclopédia Técnica", 2020, "Sala de Leitura"));
        service.cadastrarUsuario(new Usuario("U01", "Clayton", TipoUsuario.ALUNO));
        service.cadastrarUsuario(new Usuario("U02", "Prof. Ricardo", TipoUsuario.PROFESSOR));
    }

    private static void exibirMenu() {
        System.out.println("""
                
                ═══════ BIBLIOTECA ═══════
                1 - Cadastrar livro
                2 - Cadastrar usuário
                3 - Emprestar
                4 - Devolver
                5 - Listar acervo
                6 - Listar disponíveis
                7 - Buscar por título parcial
                8 - Histórico de empréstimos por usuário
                0 - Sair""");
    }

    private static void executar(int opcao) {
        try {
            switch (opcao) {
                case 1 -> cadastrarLivro();
                case 2 -> cadastrarUsuario();
                case 3 -> emprestar();
                case 4 -> devolver();
                case 5 -> service.listarAcervo().forEach(System.out::println);
                case 6 -> service.listarDisponiveis().forEach(System.out::println);
                case 7 -> buscarPorTituloParcial();
                case 8 -> consultarHistorico();
                case 0 -> { }
                default -> System.out.println("Opção inválida.");
            }
        } catch (ItemNaoEncontradoException
                 | UsuarioNaoEncontradoException
                 | ItemIndisponivelException
                 | LimiteExcedidoException
                 | UnsupportedOperationException
                 | IllegalArgumentException
                 | IllegalStateException e) {
            System.out.println("⚠️  " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️  Erro inesperado: " + e.getMessage());
        }
    }

    private static void cadastrarLivro() {
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        int ano = lerInteiro("Ano: ");
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        int paginas = lerInteiro("Páginas: ");

        service.cadastrarItem(new Livro(codigo, titulo, ano, autor, paginas));
        System.out.println("✅ Livro cadastrado com sucesso!");
    }

    private static void cadastrarUsuario() {
        System.out.print("ID: ");
        String id = scanner.nextLine();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Tipo (ALUNO, PROFESSOR, VISITANTE): ");
        String tipoTexto = scanner.nextLine().trim().toUpperCase();

        TipoUsuario tipo = TipoUsuario.valueOf(tipoTexto);
        service.cadastrarUsuario(new Usuario(id, nome, tipo));
        System.out.println("✅ Usuário cadastrado com sucesso!");
    }

    private static void emprestar() {
        System.out.print("Código do item: ");
        String codigoItem = scanner.nextLine();
        System.out.print("ID do usuário: ");
        String idUsuario = scanner.nextLine();

        Emprestimo emp = service.emprestar(codigoItem, idUsuario);
        System.out.println("✅ Empréstimo realizado! Devolução prevista para: " + emp.getDataPrevista());
    }

    private static void devolver() {
        System.out.print("Código do item: ");
        String codigoItem = scanner.nextLine();

        double multa = service.devolver(codigoItem);
        System.out.println("✅ Item devolvido com sucesso!");
        if (multa > 0) {
            System.out.printf("⚠️  Multa por atraso: R$ %.2f%n", multa);
        } else {
            System.out.println("Sem multa por atraso.");
        }
    }

    private static void buscarPorTituloParcial() {
        System.out.print("Trecho do título: ");
        String trecho = scanner.nextLine();
        List<ItemAcervo> resultados = service.buscarPorTituloParcial(trecho);
        if (resultados.isEmpty()) {
            System.out.println("Nenhum item encontrado para '" + trecho + "'.");
        } else {
            resultados.forEach(System.out::println);
        }
    }

    private static void consultarHistorico() {
        System.out.print("ID do usuário: ");
        String idUsuario = scanner.nextLine();
        List<Emprestimo> historico = service.historicoPorUsuario(idUsuario);
        if (historico.isEmpty()) {
            System.out.println("Nenhum empréstimo registrado para este usuário.");
        } else {
            historico.forEach(System.out::println);
        }
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número.");
            }
        }
    }
}