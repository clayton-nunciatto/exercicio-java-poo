package biblioteca.service.excecoes;

public class UsuarioNaoEncontradoException extends RuntimeException {
    public UsuarioNaoEncontradoException(String idUsuario) {
        super("Não existe usuário com o ID " + idUsuario);
    }
}