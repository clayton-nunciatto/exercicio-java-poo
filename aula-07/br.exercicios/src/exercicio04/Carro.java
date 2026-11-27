package exercicio04;

public class Carro extends Veiculo {
    private int portas;

    public Carro(String marca, String modelo, int ano, double valor, int portas) {
        super(marca, modelo, ano, valor);
        this.portas = portas;
    }

    public int getPortas() {
        return portas;
    }

    
}