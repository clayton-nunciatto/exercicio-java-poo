package exercicio03;

import java.util.Comparator;
import java.util.List;

public class Relatorio {

    record Aluno(String nome, double media) {}

    public static void main(String[] args) {
        List<Aluno> alunos = List.of(
                new Aluno("Ana", 8.8),
                new Aluno("Lucas", 5.2),
                new Aluno("Beatriz", 9.4),
                new Aluno("Rafael", 4.5),
                new Aluno("Marina", 7.5)
        );

        long totalAprovados = alunos.stream()
                .filter(a -> a.media() >= 7.0)
                .count();

        double mediaGeral = alunos.stream()
                .mapToDouble(Aluno::media)
                .average()
                .orElse(0.0);

        String melhorAluno = alunos.stream()
                .max(Comparator.comparingDouble(Aluno::media))
                .map(Aluno::nome)
                .orElse("Nenhum aluno");

        List<String> nomesReprovadosOrdenados = alunos.stream()
                .filter(a -> a.media() < 7.0)
                .map(Aluno::nome)
                .sorted()
                .toList();

        System.out.println("Total de aprovados: " + totalAprovados);
        System.out.printf("Média geral da turma: %.2f%n", mediaGeral);
        System.out.println("Aluno com maior média: " + melhorAluno);
        System.out.println("Reprovados (ordem alfabética): " + nomesReprovadosOrdenados);
    }
}