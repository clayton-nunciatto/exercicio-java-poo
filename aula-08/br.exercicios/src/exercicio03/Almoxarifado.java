package exercicio03;

public class Almoxarifado {
    public static void emprestarTodos(Emprestavel[] itens, String responsavel) {
        for (Emprestavel item : itens) {
            if (item.estaDisponivel()) {
                item.emprestar(responsavel);
            }
        }
    }

    public static void main(String[] args) {
        Emprestavel[] itens = {
            new Livro("Clean Code"),
            new Projetor("Epson PowerLite"),
            new Livro("Sistemas Operacionais Modernos")
        };

        emprestarTodos(itens, "Clayton");
    }
}