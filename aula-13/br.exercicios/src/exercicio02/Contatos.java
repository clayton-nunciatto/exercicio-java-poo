package exercicio02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Contatos {

    private static final Path ARQUIVO = Path.of("dados", "contatos.csv");

    static class Contato {
        private final String nome;
        private final String telefone;
        private final String email;

        public Contato(String nome, String telefone, String email) {
            this.nome = nome;
            this.telefone = telefone;
            this.email = email;
        }

        public String toCsv() {
            return String.join(";", nome, telefone, email);
        }

        public static Contato fromCsv(String linha) {
            String[] partes = linha.split(";", -1);
            if (partes.length != 3) {
                throw new IllegalArgumentException("Formato inválido de contato: " + linha);
            }
            return new Contato(partes[0].trim(), partes[1].trim(), partes[2].trim());
        }

        @Override
        public String toString() {
            return String.format("%s | Tel: %s | E-mail: %s", nome, telefone, email);
        }
    }

    public static void main(String[] args) {
        List<Contato> agenda = carregarContatos();

        try (Scanner scanner = new Scanner(System.in)) {
            int opcao;
            do {
                System.out.println("\n=== Contatos (CSV) ===");
                System.out.println("1 - Cadastrar contato");
                System.out.println("2 - Listar contatos");
                System.out.println("0 - Sair e salvar");
                System.out.print("Escolha: ");

                String entrada = scanner.nextLine().trim();
                try {
                    opcao = Integer.parseInt(entrada);
                } catch (NumberFormatException e) {
                    System.out.println("Digite um número válido.");
                    opcao = -1;
                    continue;
                }

                switch (opcao) {
                    case 1 -> {
                        System.out.print("Nome: ");
                        String nome = scanner.nextLine().trim();
                        System.out.print("Telefone: ");
                        String telefone = scanner.nextLine().trim();
                        System.out.print("E-mail: ");
                        String email = scanner.nextLine().trim();

                        if (nome.isBlank() || telefone.isBlank()) {
                            System.out.println("Nome e telefone são obrigatórios.");
                        } else {
                            agenda.add(new Contato(nome, telefone, email));
                            System.out.println("Contato adicionado na memória.");
                        }
                    }
                    case 2 -> {
                        if (agenda.isEmpty()) {
                            System.out.println("Nenhum contato cadastrado.");
                        } else {
                            for (int i = 0; i < agenda.size(); i++) {
                                System.out.println((i + 1) + ". " + agenda.get(i));
                            }
                        }
                    }
                    case 0 -> salvarContatos(agenda);
                    default -> System.out.println("Opção inválida.");
                }
            } while (opcao != 0);
        }
    }

    private static List<Contato> carregarContatos() {
        List<Contato> lista = new ArrayList<>();
        if (!Files.exists(ARQUIVO)) {
            return lista;
        }

        try {
            List<String> linhas = Files.readAllLines(ARQUIVO);
            for (int i = 0; i < linhas.size(); i++) {
                String linha = linhas.get(i);
                if (linha.isBlank()) {
                    continue;
                }
                try {
                    lista.add(Contato.fromCsv(linha));
                } catch (IllegalArgumentException e) {
                    System.err.println("Aviso na linha " + (i + 1) + ": " + e.getMessage());
                }
            }
            System.out.println("Carregados " + lista.size() + " contato(s) de " + ARQUIVO);
        } catch (IOException e) {
            System.out.println("Erro ao carregar contatos: " + e.getMessage());
        }
        return lista;
    }

    private static void salvarContatos(List<Contato> lista) {
        List<String> linhas = new ArrayList<>();
        for (Contato c : lista) {
            linhas.add(c.toCsv());
        }
        try {
            Files.createDirectories(ARQUIVO.getParent());
            Files.write(ARQUIVO, linhas);
            System.out.println("Contatos salvos em " + ARQUIVO.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("⚠️ Falha ao salvar contatos: " + e.getMessage());
        }
    }
}