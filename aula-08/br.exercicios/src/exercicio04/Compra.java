package exercicio04;

public class Compra {

	public static void main(String[] args) {
        double valorCompra = 500.00;

        Pagamento[] opcoes = {
            new Pix(),
            new CartaoCredito(1),
            new CartaoCredito(3),
            new Boleto()
        };

        System.out.printf("Valor base da compra: R$ %.2f%n%n", valorCompra);
        for (Pagamento p : opcoes) {
            double taxa = p.calcularTaxa(valorCompra);
            double total = p.calcularTotal(valorCompra);
            System.out.printf("%-38s | Taxa: R$ %6.2f | Total: R$ %6.2f%n",
                    p.descricao(), taxa, total);
        }
    }
}
