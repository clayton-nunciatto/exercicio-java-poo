package biblioteca_persistente.service;

import biblioteca_persistente.model.Emprestimo;
import biblioteca_persistente.model.ItemAcervo;
import biblioteca_persistente.model.Usuario;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class BibliotecaService {

    private static final Path PASTA_DADOS = Path.of("dados");
    private static final Path ARQUIVO_ACERVO = PASTA_DADOS.resolve("acervo.csv");
    private static final Path ARQUIVO_USUARIOS = PASTA_DADOS.resolve("usuarios.csv");
    private static final Path ARQUIVO_EMPRESTIMOS = PASTA_DADOS.resolve("emprestimos.csv");

    private final List<ItemAcervo> acervo = new ArrayList<>();
    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();

    public void cadastrarItem(ItemAcervo item) {
        if (buscarItem(item.getCodigo()) != null) {
            throw new IllegalArgumentException("Código já cadastrado: " + item.getCodigo());
        }
        acervo.add(item);
        salvarTudo();
    }

    public void cadastrarUsuario(Usuario usuario) {
        if (buscarUsuario(usuario.getId()) != null) {
            throw new IllegalArgumentException("ID já cadastrado: " + usuario.getId());
        }
        usuarios.add(usuario);
        salvarTudo();
    }

    public ItemAcervo buscarItem(String codigo) {
        if (codigo == null) return null;
        for (ItemAcervo item : acervo) {
            if (item.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return item;
            }
        }
        return null;
    }

    public Usuario buscarUsuario(String id) {
        if (id == null) return null;
        for (Usuario u : usuarios) {
            if (u.getId().equalsIgnoreCase(id.trim())) {
                return u;
            }
        }
        return null;
    }

    public List<ItemAcervo> listarAcervo() {
        return new ArrayList<>(acervo);
    }

    public Emprestimo emprestar(String codigoItem, String idUsuario) {
        ItemAcervo item = buscarItem(codigoItem);
        if (item == null) {
            throw new IllegalArgumentException("Item não encontrado: " + codigoItem);
        }
        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não encontrado: " + idUsuario);
        }
        if (!item.estaDisponivel()) {
            throw new IllegalStateException("Item indisponível: " + item.getTitulo());
        }
        if (!usuario.podePegarMais()) {
            throw new IllegalStateException("Limite de empréstimos atingido para " + usuario.getNome());
        }

        item.emprestar();
        usuario.registrarRetirada(item);
        Emprestimo emp = new Emprestimo(item, usuario);
        emprestimos.add(emp);
        salvarTudo();
        return emp;
    }

    public double devolver(String codigoItem) {
        ItemAcervo item = buscarItem(codigoItem);
        if (item == null) {
            throw new IllegalArgumentException("Item não encontrado: " + codigoItem);
        }

        Emprestimo ativo = null;
        for (Emprestimo emp : emprestimos) {
            if (emp.estaAtivo() && emp.getItem().equals(item)) {
                ativo = emp;
                break;
            }
        }
        if (ativo == null) {
            throw new IllegalStateException("Não há empréstimo ativo para o item " + codigoItem);
        }

        double multa = ativo.registrarDevolucao();
        item.devolver();
        ativo.getUsuario().registrarDevolucao(item);
        salvarTudo();
        return multa;
    }

    public void salvarTudo() {
        try {
            Files.createDirectories(PASTA_DADOS);

            List<String> linhasAcervo = new ArrayList<>();
            for (ItemAcervo item : acervo) {
                linhasAcervo.add(item.toCsv());
            }
            Files.write(ARQUIVO_ACERVO, linhasAcervo);

            List<String> linhasUsuarios = new ArrayList<>();
            for (Usuario u : usuarios) {
                linhasUsuarios.add(u.toCsv());
            }
            Files.write(ARQUIVO_USUARIOS, linhasUsuarios);

            List<String> linhasEmprestimos = new ArrayList<>();
            for (Emprestimo e : emprestimos) {
                linhasEmprestimos.add(e.toCsv());
            }
            Files.write(ARQUIVO_EMPRESTIMOS, linhasEmprestimos);
        } catch (IOException e) {
            throw new IllegalStateException("Falha ao persistir dados em disco: " + e.getMessage(), e);
        }
    }

    public void carregarTudo() {
        acervo.clear();
        usuarios.clear();
        emprestimos.clear();

        try {
            if (Files.exists(ARQUIVO_ACERVO)) {
                List<String> linhas = Files.readAllLines(ARQUIVO_ACERVO);
                for (int i = 0; i < linhas.size(); i++) {
                    if (linhas.get(i).isBlank()) continue;
                    try {
                        acervo.add(ItemAcervo.fromCsv(linhas.get(i)));
                    } catch (RuntimeException ex) {
                        System.err.println("Acervo - linha " + (i + 1) + " ignorada: " + ex.getMessage());
                    }
                }
            }

            if (Files.exists(ARQUIVO_USUARIOS)) {
                List<String> linhas = Files.readAllLines(ARQUIVO_USUARIOS);
                for (int i = 0; i < linhas.size(); i++) {
                    if (linhas.get(i).isBlank()) continue;
                    try {
                        usuarios.add(Usuario.fromCsv(linhas.get(i)));
                    } catch (RuntimeException ex) {
                        System.err.println("Usuários - linha " + (i + 1) + " ignorada: " + ex.getMessage());
                    }
                }
            }

            if (Files.exists(ARQUIVO_EMPRESTIMOS)) {
                List<String> linhas = Files.readAllLines(ARQUIVO_EMPRESTIMOS);
                for (int i = 0; i < linhas.size(); i++) {
                    if (linhas.get(i).isBlank()) continue;
                    try {
                        emprestimos.add(Emprestimo.fromCsv(linhas.get(i), this::buscarItem, this::buscarUsuario));
                    } catch (RuntimeException ex) {
                        System.err.println("Empréstimos - linha " + (i + 1) + " ignorada: " + ex.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler arquivos de persistência: " + e.getMessage());
        }
    }
}