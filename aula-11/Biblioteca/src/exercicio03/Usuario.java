package exercicio03;

public class Usuario {
    private final String nome;
    private final TipoUsuario tipo;
    private int emprestimosAtivos;

    public Usuario(String nome, TipoUsuario tipo) {
        this.nome = nome;
        this.tipo = tipo;
        this.emprestimosAtivos = 0;
    }

    public boolean podePegarEmprestado() {
        return emprestimosAtivos < tipo.getLimiteItens();
    }

    public void registrarEmprestimo() {
        if (!podePegarEmprestado()) {
            throw new IllegalStateException(nome + " atingiu o limite de "
                    + tipo.getLimiteItens() + " itens para " + tipo.name() + ".");
        }
        emprestimosAtivos++;
    }

    public static void main(String[] args) {
        Usuario ana = new Usuario("Ana", TipoUsuario.ALUNO);
        Usuario carlos = new Usuario("Carlos", TipoUsuario.PROFESSOR);

        System.out.println("Ana pode pegar? " + ana.podePegarEmprestado()
                + " (limite: " + ana.tipo.getLimiteItens() + ")");
        System.out.println("Carlos pode pegar? " + carlos.podePegarEmprestado()
                + " (prazo: " + carlos.tipo.getDiasEmprestimo() + " dias)");
    }
}