package exercicio05;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Estatisticas {

    private static final Path ARQUIVO_CATALOGO = Path.of("dados", "catalogo_produtos.csv");
    private static final Path ARQUIVO_VENDAS = Path.of("dados", "vendas_detalhadas.csv");
    private static final Path ARQUIVO_SAIDA = Path.of("dados", "estatisticas_vendas.txt");

    record Produto(String codigo, String nome, String categoria, double precoUnitario) {}

    record VendaLinha(Produto produto, int quantidade) {
        double subtotal() {
            return produto.precoUnitario() * quantidade;
        }
    }

    public static void main(String[] args) {
        criarArquivosExemploSeAusentes();

        try {
            Map<String, Produto> catalogoPorCodigo = carregarCatalogo(ARQUIVO_CATALOGO);
            List<VendaLinha> vendas = carregarVendas(ARQUIVO_VENDAS, catalogoPorCodigo);

            // 1. Faturamento total
            double faturamentoTotal = vendas.stream()
                    .mapToDouble(VendaLinha::subtotal)
                    .sum();

            // 2. Faturamento por categoria (groupingBy)
            Map<String, Double> faturamentoPorCategoria = vendas.stream()
                    .collect(Collectors.groupingBy(
                            v -> v.produto().categoria(),
                            Collectors.summingDouble(VendaLinha::subtotal)
                    ));

            // 3. Os 3 produtos mais vendidos (por quantidade total vendida)
            Map<Produto, Integer> qtdPorProduto = vendas.stream()
                    .collect(Collectors.groupingBy(
                            VendaLinha::produto,
                            Collectors.summingInt(VendaLinha::quantidade)
                    ));

            List<String> top3MaisVendidos = qtdPorProduto.entrySet().stream()
                    .sorted(Map.Entry.<Produto, Integer>comparingByValue().reversed())
                    .limit(3)
                    .map(e -> String.format("%s (%s) - %d un.",
                            e.getKey().nome(), e.getKey().codigo(), e.getValue()))
                    .toList();

            // 4. Ticket médio (faturamento total / número de registros de venda)
            double ticketMedio = vendas.stream()
                    .mapToDouble(VendaLinha::subtotal)
                    .average()
                    .orElse(0.0);

            // 5. Produtos que nunca venderam
            Set<String> codigosVendidos = vendas.stream()
                    .map(v -> v.produto().codigo())
                    .collect(Collectors.toSet());

            List<String> nuncaVendidos = catalogoPorCodigo.values().stream()
                    .filter(p -> !codigosVendidos.contains(p.codigo()))
                    .map(p -> p.nome() + " (" + p.codigo() + ")")
                    .sorted()
                    .toList();

            List<String> linhasRelatorio = montarRelatorio(
                    faturamentoTotal,
                    faturamentoPorCategoria,
                    top3MaisVendidos,
                    ticketMedio,
                    nuncaVendidos
            );

            Files.createDirectories(ARQUIVO_SAIDA.getParent());
            Files.write(ARQUIVO_SAIDA, linhasRelatorio);

            linhasRelatorio.forEach(System.out::println);
            System.out.println("\nRelatório salvo em: " + ARQUIVO_SAIDA.toAbsolutePath());

        } catch (IOException e) {
            System.out.println("Erro ao processar arquivos: " + e.getMessage());
        }
    }

    private static Map<String, Produto> carregarCatalogo(Path path) throws IOException {
        if (!Files.exists(path)) {
            return Map.of();
        }
        return Files.readAllLines(path).stream()
                .filter(l -> !l.isBlank())
                .map(l -> l.split(";", -1))
                .filter(c -> c.length == 4)
                .map(c -> new Produto(
                        c[0].trim(),
                        c[1].trim(),
                        c[2].trim(),
                        Double.parseDouble(c[3].trim().replace(",", "."))
                ))
                .collect(Collectors.toMap(Produto::codigo, p -> p, (a, b) -> a));
    }

    private static List<VendaLinha> carregarVendas(Path path, Map<String, Produto> catalogo)
            throws IOException {
        if (!Files.exists(path)) {
            return List.of();
        }
        return Files.readAllLines(path).stream()
                .filter(l -> !l.isBlank())
                .map(l -> l.split(";", -1))
                .filter(c -> c.length == 2)
                .filter(c -> catalogo.containsKey(c[0].trim()))
                .map(c -> new VendaLinha(
                        catalogo.get(c[0].trim()),
                        Integer.parseInt(c[1].trim())
                ))
                .filter(v -> v.quantidade() > 0)
                .toList();
    }

    private static List<String> montarRelatorio(
            double faturamentoTotal,
            Map<String, Double> porCategoria,
            List<String> top3,
            double ticketMedio,
            List<String> nuncaVendidos
    ) {
        String categoriasFormatadas = porCategoria.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(e -> String.format("  - %-16s: R$ %.2f", e.getKey(), e.getValue()))
                .collect(Collectors.joining(System.lineSeparator()));

        if (categoriasFormatadas.isBlank()) {
            categoriasFormatadas = "  - Nenhum dado";
        }

        String top3Formatado = top3.isEmpty()
                ? "  - Nenhuma venda registrada"
                : top3.stream()
                .map(item -> "  - " + item)
                .collect(Collectors.joining(System.lineSeparator()));

        String semVendaFormatado = nuncaVendidos.isEmpty()
                ? "  - Todos os produtos tiveram ao menos uma venda"
                : nuncaVendidos.stream()
                .map(item -> "  - " + item)
                .collect(Collectors.joining(System.lineSeparator()));

        return List.of(
                "==============================================",
                "        ESTATÍSTICAS DE VENDAS (STREAMS)",
                "==============================================",
                String.format("Faturamento total : R$ %.2f", faturamentoTotal),
                String.format("Ticket médio      : R$ %.2f", ticketMedio),
                "",
                "Faturamento por categoria:",
                categoriasFormatadas,
                "",
                "Top 3 produtos mais vendidos:",
                top3Formatado,
                "",
                "Produtos que nunca venderam:",
                semVendaFormatado,
                "=============================================="
        );
    }

    private static void criarArquivosExemploSeAusentes() {
        try {
            Files.createDirectories(ARQUIVO_CATALOGO.getParent());
            if (!Files.exists(ARQUIVO_CATALOGO)) {
                Files.write(ARQUIVO_CATALOGO, List.of(
                        "P01;Lubrificante Sintético 5W30;Lubrificantes;58.00",
                        "P02;Aditivo Combustível;Aditivos;42.00",
                        "P03;Palheta Automotiva;Acessórios;75.00",
                        "P04;Cera Líquida;Estética;39.90",
                        "P05;Aromatizante Gel;Acessórios;18.00"
                ));
            }
            if (!Files.exists(ARQUIVO_VENDAS)) {
                Files.write(ARQUIVO_VENDAS, List.of(
                        "P01;5",
                        "P02;8",
                        "P03;3",
                        "P01;4",
                        "P05;6"
                ));
            }
        } catch (IOException e) {
            System.err.println("Erro ao criar arquivos de exemplo: " + e.getMessage());
        }
    }
}