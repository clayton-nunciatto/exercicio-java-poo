package exercicio04;

public interface Pagamento {
    double calcularTaxa(double valor);

    String descricao();

    default double calcularTotal(double valor) {
        return valor + calcularTaxa(valor);
    }
}