package exercicio02;

class Avo {
    public Avo() {
        System.out.println("1 - Construtor de Avo");
    }
}

class Mae extends Avo {
    public Mae() {
        super(); // implícito se omitido
        System.out.println("2 - Construtor de Mae");
    }
}

class Filha extends Mae {
    public Filha() {
        super(); // implícito se omitido
        System.out.println("3 - Construtor de Filha");
    }
}

public class Ordem {
    public static void main(String[] args) {
        new Filha();

        /*
         * Ordem impressa:
         * 1 - Construtor de Avo
         * 2 - Construtor de Mae
         * 3 - Construtor de Filha
         *
         * Por quê?
         * O Java sempre inicializa a cadeia de herança de cima para baixo (da superclasse
         * mais ancestral até a subclasse mais específica). Cada construtor invoca primeiro o
         * construtor da sua superclasse imediata via super(...), garantindo que a base do
         * objeto exista antes de inicializar os atributos e comportamentos das camadas seguintes.
         */
    }
}