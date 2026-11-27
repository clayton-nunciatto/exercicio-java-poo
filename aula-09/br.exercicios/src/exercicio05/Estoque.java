package exercicio05;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Estoque {

    static class Produto {
        private final String codigo;
        private final String nome;
        private final String categoria;
        private final double precoUnitario;
        private final int estoqueMinimo;
        private int quantidade;

        public Produto(String codigo, String nome, String categoria,
                       double precoUnitario, int quantidade, int estoqueMinimo) {
            this.codigo = codigo;
            this.nome = nome;
            this.categoria = categoria;
            this.precoUnitario = precoUnitario;
            this.quantidade = quantidade;
            this.estoqueMinimo = estoqueMinimo;
        }

        public String getCodigo() {
            return codigo;
        }

        public String getNome() {
            return nome;
        }

        public String getCategoria() {
            return categoria;
        }

        public double getPrecoUnitario() {
            return precoUnitario;
        }

        public int getQuantidade() {
            return quantidade;
        }

        public int getEstoqueMinimo() {
            return estoqueMinimo;
        }

        public boolean abaixoDoMinimo() {
            return quantidade < estoqueMinimo;
        }

        public double getValorTotal() {
            return precoUnitario * quantidade;
        }

        public void baixarEstoque(int qtdVendida) {
            if (qtdVendida <= 0) {
                throw new IllegalArgumentException("Quantidade da venda deve ser positiva.");
            }
            if (qtdVendida > quantidade) {
                throw new IllegalStateException(
                        "Estoque insuficiente para '" + nome + "'. Disponível: " + quantidade);
            }
            this.quantidade -= qtdVendida;
        }

        @Override
        public String toString() {
            return String.format("[%s] %s (%s) | Qtd: %d (mín: %d) | Unit: R$ %.2f",
                    codigo, nome, categoria, quantidade, estoqueMinimo, precoUnitario);
        }
    }

    private final Map<String, Produto> produtosPorCodigo = new HashMap<>();
    private final Set<String> categorias = new HashSet<>();

    public boolean cadastrar(Produto produto) {
        if (produtosPorCodigo.containsKey(produto.getCodigo())) {
            System.out.println("Cadastro rejeitado: código '" + produto.getCodigo() + "' já existe.");
            return false;
        }
        produtosPorCodigo.put(produto.getCodigo(), produto);
        categorias.add(produto.getCategoria());
        return true;
    }

    public boolean vender(String codigo, int quantidade) {
        Produto produto = produtosPorCodigo.get(codigo);
        if (produto == null) {
            System.out.println("Venda recusada: produto com código '" + codigo + "' não encontrado.");
            return false;
        }
        try {
            produto.baixarEstoque(quantidade);
            System.out.printf("Venda realizada: %d un. de '%s'. Saldo restante: %d%n",
                    quantidade, produto.getNome(), produto.getQuantidade());
            return true;
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Venda recusada: " + e.getMessage());
            return false;
        }
    }

    public void imprimirAbaixoDoMinimo() {
        System.out.println("\n=== Produtos Abaixo do Estoque Mínimo ===");
        boolean encontrou = false;
        for (Produto p : produtosPorCodigo.values()) {
            if (p.abaixoDoMinimo()) {
                System.out.println(p);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum produto abaixo do estoque mínimo.");
        }
    }

    public double calcularValorTotalEstoque() {
        double total = 0.0;
        for (Produto p : produtosPorCodigo.values()) {
            total += p.getValorTotal();
        }
        return total;
    }

    public Set<String> getCategorias() {
        return new HashSet<>(categorias);
    }

    public static void main(String[] args) {
        Estoque estoque = new Estoque();

        estoque.cadastrar(new Produto("P01", "Teclado Mecânico", "Periféricos", 250.0, 10, 4));
        estoque.cadastrar(new Produto("P02", "Mouse Sem Fio", "Periféricos", 120.0, 3, 5));
        estoque.cadastrar(new Produto("P03", "Cabo USB-C", "Acessórios", 35.0, 20, 10));
        estoque.cadastrar(new Produto("P01", "Duplicado", "Periféricos", 100.0, 2, 1)); // rejeitado

        estoque.vender("P01", 7);  // baixa para 3 (fica abaixo do mínimo 4)
        estoque.vender("P02", 10); // recusado por estoque insuficiente

        estoque.imprimirAbaixoDoMinimo();
        System.out.printf("%nValor total do estoque: R$ %.2f%n", estoque.calcularValorTotalEstoque());
        System.out.println("Categorias cadastradas: " + estoque.getCategorias());
    }
}
