package exercicio01;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Diario {

    private static final Path ARQUIVO = Path.of("dados", "diario.txt");
    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void main(String[] args) {
        exibirEntradasAnteriores();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("\nDigite uma frase para registrar no diário: ");
            String frase = scanner.nextLine().trim();

            if (frase.isBlank()) {
                System.out.println("Nenhuma frase registrada (entrada vazia).");
                return;
            }

            String agora = LocalDateTime.now().format(FORMATO_DATA);
            String linha = agora + " | " + frase;

            Files.createDirectories(ARQUIVO.getParent());
            Files.write(
                    ARQUIVO,
                    List.of(linha),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

            System.out.println("Entrada salva em: " + ARQUIVO.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Falha ao acessar o arquivo do diário: " + e.getMessage());
        }
    }

    private static void exibirEntradasAnteriores() {
        System.out.println("=== Entradas Registradas ===");
        if (!Files.exists(ARQUIVO)) {
            System.out.println("(Nenhuma entrada anterior encontrada)");
            return;
        }

        try {
            List<String> linhas = Files.readAllLines(ARQUIVO);
            if (linhas.isEmpty()) {
                System.out.println("(Arquivo vazio)");
                return;
            }
            for (String linha : linhas) {
                System.out.println(linha);
            }
        } catch (IOException e) {
            System.out.println("Falha ao ler o diário: " + e.getMessage());
        }
    }
}