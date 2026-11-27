package exercicio04;

import java.util.List;
import java.util.Optional;

public class Busca {

    static class ProdutoNaoEncontradoException extends RuntimeException {
        public ProdutoNaoEncontradoException(String codigo) {
            super("Produto não encontrado para o código: " + codigo);
        }
    }

    record Produto(String codigo, String nome, double preco) {}

    public static Optional<Produto> buscarPorCodigo(List<Produto> catalogo, String codigo) {
        return catalogo.stream()
                .filter(p -> p.codigo().equalsIgnoreCase(codigo))
                .findFirst();
    }

    public static void main(String[] args) {
        List<Produto> catalogo = List.of(
                new Produto("P01", "Aditivo Radiador", 45.00),
                new Produto("P02", "Palheta Silicone", 78.00)
        );

        // 1. ifPresent: executa apenas se existir
        buscarPorCodigo(catalogo, "P01")
                .ifPresent(p -> System.out.println("1. ifPresent -> Encontrado: " + p.nome()));

        // 2. orElse: retorna um produto padrão caso ausente
        Produto padrao = buscarPorCodigo(catalogo, "P99")
                .orElse(new Produto("P00", "Item Padrão", 0.0));
        System.out.println("2. orElse -> Resultado: " + padrao);

        // 3. orElseThrow: lança exceção personalizada quando ausente
        try {
            Produto obrigatorio = buscarPorCodigo(catalogo, "P99")
                    .orElseThrow(() -> new ProdutoNaoEncontradoException("P99"));
            System.out.println(obrigatorio);
        } catch (ProdutoNaoEncontradoException e) {
            System.out.println("3. orElseThrow -> Exceção capturada: " + e.getMessage());
        }
    }
}