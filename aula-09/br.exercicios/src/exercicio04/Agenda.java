package exercicio04;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Agenda {
    public static void main(String[] args) {
        Map<String, String> contatos = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Agenda Telefônica ===");
            System.out.println("1 - Adicionar");
            System.out.println("2 - Buscar");
            System.out.println("3 - Remover");
            System.out.println("4 - Listar tudo");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1" -> {
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine().trim();
                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine().trim();
                    contatos.put(nome, telefone);
                    System.out.println("Contato salvo.");
                }
                case "2" -> {
                    System.out.print("Nome para buscar: ");
                    String nome = scanner.nextLine().trim();
                    String telefone = contatos.get(nome);
                    if (telefone != null) {
                        System.out.println(nome + " -> " + telefone);
                    } else {
                        System.out.println("Contato '" + nome + "' não encontrado.");
                    }
                }
                case "3" -> {
                    System.out.print("Nome para remover: ");
                    String nome = scanner.nextLine().trim();
                    if (contatos.remove(nome) != null) {
                        System.out.println("Contato removido.");
                    } else {
                        System.out.println("Contato não encontrado para remoção.");
                    }
                }
                case "4" -> {
                    if (contatos.isEmpty()) {
                        System.out.println("Agenda vazia.");
                    } else {
                        for (Map.Entry<String, String> entry : contatos.entrySet()) {
                            System.out.println(entry.getKey() + " -> " + entry.getValue());
                        }
                    }
                }
                case "0" -> {
                    System.out.println("Encerrando agenda.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }
}
