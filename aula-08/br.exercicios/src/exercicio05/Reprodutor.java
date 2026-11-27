package exercicio05;

public class Reprodutor {
    public static void main(String[] args) {
        Midia[] playlist = {
            new Musica("Time", 413, "Pink Floyd", 9.8),
            new Podcast("Arquitetura de Sistemas Distribuídos", 2400, 87),
            new Video("Keynote Cloud & HPC", 1850, "1080p", 640.0)
        };

        System.out.println("=== Reproduzindo playlist ===");
        for (Midia midia : playlist) {
            midia.reproduzir();
        }

        System.out.println("\n=== Baixando itens baixáveis ===");
        /*
         * Por que o instanceof com pattern matching se justifica aqui?
         * A hierarquia de Midia não obriga toda mídia a ser baixável (Podcast só é transmitido/ouvido,
         * não implementa Baixavel). Como a playlist é um Midia[], o tipo estático da variável é Midia,
         * que não expõe baixar() nem getTamanhoMb(). Usar 'if (midia instanceof Baixavel baixavel)'
         * verifica em tempo de execução se o objeto assina essa capacidade opcional e já faz o cast
         * com segurança, sem exigir métodos vazios ou exceções em Podcast.
         */
        for (Midia midia : playlist) {
            if (midia instanceof Baixavel baixavel) {
                baixavel.baixar();
            }
        }
    }
}