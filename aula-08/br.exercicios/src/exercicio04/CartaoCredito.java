package exercicio04;

public class CartaoCredito implements Pagamento {
    private final int parcelas;
    private final double taxaAdicionalPorParcela;

    public CartaoCredito(int parcelas) {
        if (parcelas < 1) {
            throw new IllegalArgumentException("Número de parcelas deve ser pelo menos 1.");
        }
        this.parcelas = parcelas;
        // Ex.: 3,5% base + 0,5% a partir da 2ª parcela
        this.taxaAdicionalPorParcela = parcelas > 1 ? (parcelas - 1) * 0.005 : 0.0;
    }

    @Override
    public double calcularTaxa(double valor) {
        double aliquota = 0.035 + taxaAdicionalPorParcela;
        return valor * aliquota;
    }

    @Override
    public String descricao() {
        return String.format("Cartão de Crédito (%dx)", parcelas);
    }
}
