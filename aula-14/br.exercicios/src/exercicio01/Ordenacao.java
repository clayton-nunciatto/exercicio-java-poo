package exercicio01;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Ordenacao {

    record Produto(String nome, String categoria, double preco) {
        @Override
        public String toString() {
            return String.format("%-22s | %-14s | R$ %6.2f", nome, categoria, preco);
        }
    }

    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>(List.of(
                new Produto("Teclado Mecânico", "Periféricos", 280.00),
                new Produto("Mouse Sem Fio", "Periféricos", 120.00),
                new Produto("Cabo USB-C", "Acessórios", 35.00),
                new Produto("Hub USB", "Acessórios", 35.00),
                new Produto("Monitor 27", "Monitores", 1350.00)
        ));

        System.out.println("=== 1. Por preço (crescente) ===");
        List<Produto> porPreco = new ArrayList<>(produtos);
        porPreco.sort(Comparator.comparingDouble(Produto::preco));
        porPreco.forEach(System.out::println);

        System.out.println("\n=== 2. Por nome (alfabética) ===");
        List<Produto> porNome = new ArrayList<>(produtos);
        porNome.sort(Comparator.comparing(Produto::nome));
        porNome.forEach(System.out::println);

        System.out.println("\n=== 3. Por categoria e depois preço ===");
        List<Produto> porCategoriaEPreco = new ArrayList<>(produtos);
        porCategoriaEPreco.sort(
                Comparator.comparing(Produto::categoria)
                        .thenComparingDouble(Produto::preco)
        );
        porCategoriaEPreco.forEach(System.out::println);
    }
}