package exercicio02;

public class Play {

	public static void main(String[] args) {
        Turma turma = new Turma();
        turma.matricular(new Aluno("Ana", "1001", 8.5));
        turma.matricular(new Aluno("Bruno", "1002", 5.5));
        turma.matricular(new Aluno("Carla", "1003", 9.0));

        System.out.println("Busca 1002: " + turma.buscarPorMatricula("1002"));
        System.out.println("Aprovados: " + turma.listarAprovados());
        System.out.printf("Média da turma: %.2f%n", turma.calcularMediaDaTurma());

        turma.remover("1002");
        System.out.println("Busca 1002 após remoção: " + turma.buscarPorMatricula("1002"));
    }
}
