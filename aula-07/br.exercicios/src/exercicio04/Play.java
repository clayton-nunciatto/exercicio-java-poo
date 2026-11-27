package exercicio04;

public class Play {

	public static void main(String[] args) {
        Carro carro = new Carro("Volkswagen", "Polo", 2025, 95000.0, 4);
        Moto moto = new Moto("Honda", "CB 300F", 2025, 24000.0);

        System.out.printf("IPVA do Carro (%s %s, %d portas): R$ %.2f%n",
                carro.marca, carro.modelo, carro.getPortas(), carro.calcularIpva());
        System.out.printf("IPVA da Moto (%s %s): R$ %.2f%n",
                moto.marca, moto.modelo, moto.calcularIpva());
    }
}
