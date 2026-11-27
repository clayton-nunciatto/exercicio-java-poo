package exercicio03;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Igualdade {

    static class Aluno {
        private final String nome;
        private final String matricula;

        public Aluno(String nome, String matricula) {
            this.nome = nome;
            this.matricula = matricula;
        }

        // Comente equals() e hashCode() abaixo para testar o comportamento sem sobrescrita
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Aluno outro)) return false;
            return Objects.equals(matricula, outro.matricula);
        }

        @Override
        public int hashCode() {
            return Objects.hash(matricula);
        }
    }

    public static void main(String[] args) {
        List<Aluno> lista = new ArrayList<>();
        lista.add(new Aluno("Ana", "2026-01"));

        Aluno mesmoCodigoOutroObjeto = new Aluno("Ana Silva", "2026-01");
        boolean contem = lista.contains(mesmoCodigoOutroObjeto);

        System.out.println("lista.contains(mesmoCodigoOutroObjeto): " + contem);

        /*
         * Resultados observados:
         * 1. SEM sobrescrever equals/hashCode:
         *    lista.contains(mesmoCodigoOutroObjeto) retorna FALSE, pois o método herdado de
         *    Object compara referências de memória (==) e são duas instâncias diferentes.
         *
         * 2. COM equals/hashCode sobrescritos pela matrícula:
         *    lista.contains(mesmoCodigoOutroObjeto) retorna TRUE, pois equals() compara as
         *    matrículas e considera os dois objetos equivalentes para a lógica da coleção.
         */
    }
}