package exercicio01;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListaDeCompras {
    public static void main(String[] args) {
        List<String> itens = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite os itens da compra (digite 'fim' para encerrar):");
        while (true) {
            String entrada = scanner.nextLine().trim();
            if (entrada.equalsIgnoreCase("fim")) {
                break;
            }
            if (!entrada.isBlank()) {
                itens.add(entrada);
            }
        }

        exibirLista(itens);

        System.out.print("\nDigite o nome de um item para remover (ou Enter para pular): ");
        String itemRemover = scanner.nextLine().trim();

        if (!itemRemover.isBlank()) {
            boolean removido = itens.removeIf(item -> item.equalsIgnoreCase(itemRemover));
            if (removido) {
                System.out.println("Item '" + itemRemover + "' removido com sucesso.");
            } else {
                System.out.println("Item '" + itemRemover + "' não encontrado na lista.");
            }
            exibirLista(itens);
        }

        scanner.close();
    }

    private static void exibirLista(List<String> itens) {
        System.out.println("\n=== Lista de Compras ===");
        if (itens.isEmpty()) {
            System.out.println("(vazia)");
        } else {
            for (int i = 0; i < itens.size(); i++) {
                System.out.println((i + 1) + ". " + itens.get(i));
            }
        }
        System.out.println("Total de itens: " + itens.size());
    }
}