package exercicio02;

import java.util.ArrayList;
import java.util.List;

public class Refatorar {

    record Aluno(String nome, String matricula, double media) {}

    public static void main(String[] args) {
        List<Aluno> turma = List.of(
                new Aluno("Ana", "1001", 8.5),
                new Aluno("Bruno", "1002", 5.5),
                new Aluno("Carla", "1003", 9.0),
                new Aluno("Diego", "1004", 4.0)
        );

        // --- 1. FILTER: alunos aprovados (média >= 7.0) ---
        /*
         * Versão antiga (laço for-each):
         * List<Aluno> aprovados = new ArrayList<>();
         * for (Aluno a : turma) {
         *     if (a.media() >= 7.0) {
         *         aprovados.add(a);
         *     }
         * }
         */
        List<Aluno> aprovados = turma.stream()
                .filter(a -> a.media() >= 7.0)
                .toList();
        System.out.println("Aprovados: " + aprovados);

        // --- 2. MAP: extrair apenas os nomes ---
        /*
         * Versão antiga (laço for-each):
         * List<String> nomes = new ArrayList<>();
         * for (Aluno a : turma) {
         *     nomes.add(a.nome());
         * }
         */
        List<String> nomes = turma.stream()
                .map(Aluno::nome)
                .toList();
        System.out.println("Nomes: " + nomes);

        // --- 3. CONTAGEM: quantidade de alunos com média abaixo de 6.0 ---
        /*
         * Versão antiga (laço for-each):
         * long reprovados = 0;
         * for (Aluno a : turma) {
         *     if (a.media() < 6.0) {
         *         reprovados++;
         *     }
         * }
         */
        long reprovados = turma.stream()
                .filter(a -> a.media() < 6.0)
                .count();
        System.out.println("Quantidade abaixo de 6.0: " + reprovados);
    }
}
