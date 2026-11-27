package exercicio04;

public class Cadastro {

    public static void cadastrar(String nome, int idade) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório e não pode ser vazio.");
        }
        if (idade < 0 || idade > 120) {
            throw new IllegalArgumentException("Idade deve estar entre 0 e 120 anos. Informado: " + idade);
        }
        System.out.println("Cadastro realizado com sucesso: " + nome + " (" + idade + " anos).");
    }

    public static void main(String[] args) {
        testarCadastro("Mariana", 28);   // válido
        testarCadastro("", 25);          // nome vazio
        testarCadastro("Pedro", -5);       // idade < 0
        testarCadastro("Helena", 145);     // idade > 120
    }

    private static void testarCadastro(String nome, int idade) {
        try {
            cadastrar(nome, idade);
        } catch (IllegalArgumentException e) {
            System.out.println("Falha no cadastro: " + e.getMessage());
        }
    }
}