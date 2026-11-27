package exercicio04;

public record Endereco(String rua, String cidade, String uf) {
    public Endereco {
        if (rua == null || rua.isBlank()) {
            throw new IllegalArgumentException("Rua é obrigatória.");
        }
        if (cidade == null || cidade.isBlank()) {
            throw new IllegalArgumentException("Cidade é obrigatória.");
        }
        if (uf == null || uf.length() != 2) {
            throw new IllegalArgumentException("UF deve conter exatamente 2 letras.");
        }
    }

    public static void main(String[] args) {
        Endereco e1 = new Endereco("Av. Brasil, 100", "Hortolândia", "SP");
        Endereco e2 = new Endereco("Av. Brasil, 100", "Hortolândia", "SP");

        System.out.println("toString(): " + e1);
        System.out.println("e1 == e2: " + (e1 == e2));
        System.out.println("e1.equals(e2): " + e1.equals(e2));

        Coordenada c1 = new Coordenada(-22.8583, -47.2200);
        Coordenada c2 = new Coordenada(-22.8583, -47.2200);
        System.out.println("Coordenada: " + c1 + " | equals: " + c1.equals(c2));
    }
}
