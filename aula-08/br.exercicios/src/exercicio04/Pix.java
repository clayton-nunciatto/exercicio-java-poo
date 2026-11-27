package exercicio04;

public class Pix implements Pagamento {
    @Override
    public double calcularTaxa(double valor) {
        return 0.0;
    }

    @Override
    public String descricao() {
        return "PIX (sem taxa)";
    }
}