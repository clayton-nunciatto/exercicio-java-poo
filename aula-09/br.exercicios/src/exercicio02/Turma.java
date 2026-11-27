package exercicio02;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private final List<Aluno> alunos = new ArrayList<>();

    public void matricular(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não pode ser nulo.");
        }
        if (buscarPorMatricula(aluno.getMatricula()) != null) {
            throw new IllegalArgumentException("Já existe aluno com matrícula " + aluno.getMatricula());
        }
        alunos.add(aluno);
    }

    public Aluno buscarPorMatricula(String matricula) {
        for (Aluno aluno : alunos) {
            if (aluno.getMatricula().equals(matricula)) {
                return aluno;
            }
        }
        return null;
    }

    public boolean remover(String matricula) {
        Aluno encontrado = buscarPorMatricula(matricula);
        if (encontrado != null) {
            return alunos.remove(encontrado);
        }
        return false;
    }

    public List<Aluno> listarAprovados() {
        List<Aluno> aprovados = new ArrayList<>();
        for (Aluno aluno : alunos) {
            if (aluno.getMedia() >= 7.0) {
                aprovados.add(aluno);
            }
        }
        return aprovados;
    }

    public double calcularMediaDaTurma() {
        if (alunos.isEmpty()) {
            return 0.0;
        }
        double soma = 0.0;
        for (Aluno aluno : alunos) {
            soma += aluno.getMedia();
        }
        return soma / alunos.size();
    }

    
}