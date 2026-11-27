package exercicio03;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class LeituraRobusta {

    private static final Path ARQUIVO = Path.of("dados", "notas.csv");

    record RegistroNota(String aluno, double nota) {}

    public static void main(String[] args) {
        prepararArquivoDeExemploComErros();

        List<RegistroNota> validos = new ArrayList<>();
        List<String> problemas = new ArrayList<>();

        if (!Files.exists(ARQUIVO)) {
            System.out.println("Arquivo não encontrado: " + ARQUIVO);
            return;
        }

        try {
            List<String> linhas = Files.readAllLines(ARQUIVO);

            for (int i = 0; i < linhas.size(); i++) {
                int numeroLinha = i + 1;
                String linha = linhas.get(i);

                if (linha.isBlank()) {
                    problemas.add("Linha " + numeroLinha + ": linha em branco");
                    continue;
                }

                String[] partes = linha.split(";", -1);
                if (partes.length != 2 || partes[0].isBlank() || partes[1].isBlank()) {
                    problemas.add("Linha " + numeroLinha + " [\"" + linha + "\"]: campo faltando ou vazio");
                    continue;
                }

                try {
                    String aluno = partes[0].trim();
                    double nota = Double.parseDouble(partes[1].trim().replace(",", "."));
                    validos.add(new RegistroNota(aluno, nota));
                } catch (NumberFormatException e) {
                    problemas.add("Linha " + numeroLinha + " [\"" + linha
                            + "\"]: nota inválida ('" + partes[1].trim() + "')");
                }
            }
        } catch (IOException e) {
            System.out.println("Falha de I/O ao ler arquivo: " + e.getMessage());
            return;
        }

        System.out.println("=== Linhas Válidas Carregadas (" + validos.size() + ") ===");
        for (RegistroNota r : validos) {
            System.out.printf("- %s: %.2f%n", r.aluno(), r.nota());
        }

        System.out.println("\n=== Linhas com Problema (" + problemas.size() + ") ===");
        for (String erro : problemas) {
            System.out.println("- " + erro);
        }
    }

    private static void prepararArquivoDeExemploComErros() {
        List<String> linhasExemplo = List.of(
                "Ana;8.5",
                "",
                "Bruno",
                "Carlos;oito",
                "Marina;9.25"
        );
        try {
            Files.createDirectories(ARQUIVO.getParent());
            Files.write(ARQUIVO, linhasExemplo);
        } catch (IOException e) {
            System.err.println("Não foi possível preparar notas.csv: " + e.getMessage());
        }
    }
}