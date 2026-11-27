package exercicio03;

public class Projetor implements Emprestavel {
    private final String modelo;
    private boolean disponivel = true;
    private String comQuem;

    public Projetor(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public void emprestar(String responsavel) {
        if (!disponivel) {
            System.out.println("Projetor '" + modelo + "' já está emprestado para " + comQuem);
            return;
        }
        this.disponivel = false;
        this.comQuem = responsavel;
        System.out.println("Projetor '" + modelo + "' emprestado para " + responsavel);
    }

    @Override
    public void devolver() {
        this.disponivel = true;
        this.comQuem = null;
    }

    @Override
    public boolean estaDisponivel() {
        return disponivel;
    }
}