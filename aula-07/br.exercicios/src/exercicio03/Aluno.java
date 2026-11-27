package exercicio03;

import java.util.Objects;

public class Aluno {
    private String nome;
    private String matricula;

    public Aluno(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    // Comente este método (e o hashCode) para testar a diferença sem sobrescrita
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Aluno outro)) return false;
        return Objects.equals(this.matricula, outro.matricula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matricula);
    }

    @Override
    public String toString() {
        return nome + " [matrícula: " + matricula + "]";
    }

    public static void main(String[] args) {
        Aluno a1 = new Aluno("Ana", "2026A");
        Aluno a2 = new Aluno("Ana Maria", "2026A");

        System.out.println("a1 == a2: " + (a1 == a2));
        System.out.println("a1.equals(a2): " + a1.equals(a2));

        Aluno[] turma = {
            new Aluno("Lucas", "2026L"),
            a1,
            new Aluno("Marina", "2026M")
        };

        Aluno procurado = new Aluno("Qualquer Nome", "2026A");
        boolean encontrado = false;

        for (Aluno aluno : turma) {
            if (aluno.equals(procurado)) {
                encontrado = true;
                System.out.println("Encontrado na turma: " + aluno);
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Aluno não encontrado na turma.");
        }

        /*
         * O que muda ao comentar @Override de equals():
         * O método herdado de Object passa a ser usado, comparando apenas endereços de memória
         * (equivalente a ==). Como a1, a2 e procurado são instâncias distintas, a1.equals(a2)
         * vira false e a busca no vetor Aluno[] não encontra o aluno pela matrícula.
         */
    }
}