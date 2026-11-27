package exercicio04;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Relatorio {

    private static final Path ARQUIVO_VENDAS = Path.of("dados", "vendas.csv");
    private static final Path ARQUIVO_RELATORIO = Path.of("dados", "relatorio.txt");

    public static void main(String[] args) {
        criarVendasExemploSeNaoExistir();

        if (!Files.exists(ARQUIVO_VENDAS)) {
            System.out.println("Arquivo de vendas não encontrado: " + ARQUIVO_VENDAS);
            return;
        }

        double totalGeral = 0.0;
        int totalVendas = 0;
        Map<String, Integer> quantidadePorProduto = new HashMap<>();

        try (BufferedReader reader = Files.newBufferedReader(ARQUIVO_VENDAS)) {
            String linha;
            int numLinha = 0;

            while ((linha = reader.readLine()) != null) {
                numLinha++;
                if (linha.isBlank()) {
                    continue;
                }

                String[] campos = linha.split(";");
                if (campos.length != 3) {
                    System.err.println("Linha " + numLinha + " ignorada (campos inválidos): " + linha);
                    continue;
                }

                try {
                    String produto = campos[0].trim();
                    int quantidade = Integer.parseInt(campos[1].trim());
                    double valorUnitario = Double.parseDouble(campos[2].trim().replace(",", "."));

                    if (produto.isEmpty() || quantidade <= 0 || valorUnitario < 0) {
                        System.err.println("Linha " + numLinha + " ignorada (valores fora da regra): " + linha);
                        continue;
                    }

                    double subtotal = quantidade * valorUnitario;
                    totalGeral += subtotal;
                    totalVendas++;

                    quantidadePorProduto.merge(produto, quantidade, Integer::sum);
                } catch (NumberFormatException e) {
                    System.err.println("Linha " + numLinha + " ignorada (número inválido): " + linha);
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler vendas.csv: " + e.getMessage());
            return;
        }

        String produtoMaisVendido = "Nenhum";
        int maiorQuantidade = 0;
        for (Map.Entry<String, Integer> entry : quantidadePorProduto.entrySet()) {
            if (entry.getValue() > maiorQuantidade) {
                maiorQuantidade = entry.getValue();
                produtoMaisVendido = entry.getKey();
            }
        }

        double mediaPorVenda = totalVendas > 0 ? totalGeral / totalVendas : 0.0;

        String resumoMaisVendido = totalVendas > 0
                ? String.format("%s (%d unidades)", produtoMaisVendido, maiorQuantidade)
                : "N/A";

        List<String> linhasRelatorio = List.of(
                "==========================================",
                "        RELATÓRIO CONSOLIDADO DE VENDAS",
                "==========================================",
                String.format("Total de vendas válidas : %d", totalVendas),
                String.format("Total geral             : R$ %.2f", totalGeral),
                String.format("Média por venda         : R$ %.2f", mediaPorVenda),
                String.format("Produto mais vendido    : %s", resumoMaisVendido),
                "=========================================="
        );

        try {
            Files.createDirectories(ARQUIVO_RELATORIO.getParent());
            Files.write(ARQUIVO_RELATORIO, linhasRelatorio);

            for (String l : linhasRelatorio) {
                System.out.println(l);
            }
            System.out.println("\nRelatório gravado em: " + ARQUIVO_RELATORIO.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Falha ao gravar relatorio.txt: " + e.getMessage());
        }
    }

    private static void criarVendasExemploSeNaoExistir() {
        if (Files.exists(ARQUIVO_VENDAS)) {
            return;
        }
        List<String> dados = List.of(
                "Aditivo Combustível;4;42.90",
                "Lubrificante Sintético 5W30;6;58.00",
                "Palheta Automotiva;2;75.00",
                "Lubrificante Sintético 5W30;3;58.00"
        );
        try {
            Files.createDirectories(ARQUIVO_VENDAS.getParent());
            Files.write(ARQUIVO_VENDAS, dados);
        } catch (IOException e) {
            System.err.println("Erro ao criar vendas.csv de exemplo: " + e.getMessage());
        }
    }
}