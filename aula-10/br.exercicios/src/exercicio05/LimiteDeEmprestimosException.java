package exercicio05;

public class LimiteDeEmprestimosException extends RuntimeException {
    public LimiteDeEmprestimosException(String usuario, int limite) {
        super(String.format("Usuário '%s' atingiu o limite de %d empréstimos ativos.",
                usuario, limite));
    }
}