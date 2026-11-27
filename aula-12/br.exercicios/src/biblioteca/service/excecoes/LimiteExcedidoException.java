package biblioteca.service.excecoes;

public class LimiteExcedidoException extends RuntimeException {
    public LimiteExcedidoException(String nomeUsuario, int limite) {
        super("O usuário '" + nomeUsuario + "' já atingiu o limite de " + limite + " itens.");
    }
}