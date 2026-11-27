package exercicio03;

public interface Emprestavel {
    void emprestar(String responsavel);

    void devolver();

    boolean estaDisponivel();
}