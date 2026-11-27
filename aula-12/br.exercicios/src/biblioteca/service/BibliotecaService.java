package biblioteca.service;

import biblioteca.model.Emprestimo;
import biblioteca.model.ItemAcervo;
import biblioteca.model.Usuario;
import biblioteca.service.excecoes.ItemIndisponivelException;
import biblioteca.service.excecoes.ItemNaoEncontradoException;
import biblioteca.service.excecoes.LimiteExcedidoException;
import biblioteca.service.excecoes.UsuarioNaoEncontradoException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BibliotecaService {

    // Mapa para acesso O(1) por código normalizado, mantendo a lista caso necessário
    private final Map<String, ItemAcervo> acervoPorCodigo = new HashMap<>();
    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();

    /**
     * Cadastra um novo item no acervo da biblioteca.
     *
     * @param item instância de {@link ItemAcervo} a ser adicionada
     * @throws IllegalArgumentException se o item for nulo ou já existir item com o mesmo código
     */
    public void cadastrarItem(ItemAcervo item) {
        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo.");
        }
        String chave = item.getCodigo().toUpperCase();
        if (acervoPorCodigo.containsKey(chave)) {
            throw new IllegalArgumentException("Já existe item com o código " + item.getCodigo());
        }
        acervoPorCodigo.put(chave, item);
    }

    /**
     * Busca um item do acervo pelo código exato (sem diferenciar maiúsculas/minúsculas).
     *
     * @param codigo código identificador do item
     * @return o {@link ItemAcervo} encontrado ou {@code null} se não existir
     */
    public ItemAcervo buscarItem(String codigo) {
        if (codigo == null) {
            return null;
        }
        return acervoPorCodigo.get(codigo.trim().toUpperCase());
    }

    /**
     * Busca itens cujo título contenha o trecho informado (sem diferenciar maiúsculas/minúsculas).
     *
     * @param trecho fragmento do título desejado
     * @return lista de itens correspondentes
     */
    public List<ItemAcervo> buscarPorTituloParcial(String trecho) {
        List<ItemAcervo> encontrados = new ArrayList<>();
        if (trecho == null || trecho.isBlank()) {
            return encontrados;
        }
        String termo = trecho.trim().toLowerCase();
        for (ItemAcervo item : acervoPorCodigo.values()) {
            if (item.getTitulo().toLowerCase().contains(termo)) {
                encontrados.add(item);
            }
        }
        return encontrados;
    }

    /**
     * Retorna uma cópia defensiva de todos os itens cadastrados no acervo.
     *
     * @return nova lista contendo os itens do acervo
     */
    public List<ItemAcervo> listarAcervo() {
        return new ArrayList<>(acervoPorCodigo.values());
    }

    /**
     * Retorna os itens atualmente disponíveis para empréstimo.
     *
     * @return lista de itens disponíveis
     */
    public List<ItemAcervo> listarDisponiveis() {
        List<ItemAcervo> disponiveis = new ArrayList<>();
        for (ItemAcervo item : acervoPorCodigo.values()) {
            if (item.estaDisponivel()) {
                disponiveis.add(item);
            }
        }
        return disponiveis;
    }

    /**
     * Cadastra um novo usuário no sistema da biblioteca.
     *
     * @param usuario instância de {@link Usuario} a ser cadastrada
     * @throws IllegalArgumentException se o usuário for nulo ou já existir usuário com o mesmo ID
     */
    public void cadastrarUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não pode ser nulo.");
        }
        if (buscarUsuario(usuario.getId()) != null) {
            throw new IllegalArgumentException("Já existe usuário com o ID " + usuario.getId());
        }
        usuarios.add(usuario);
    }

    /**
     * Busca um usuário pelo seu ID.
     *
     * @param id identificador do usuário
     * @return o {@link Usuario} encontrado ou {@code null} se não existir
     */
    public Usuario buscarUsuario(String id) {
        if (id == null) {
            return null;
        }
        for (Usuario u : usuarios) {
            if (u.getId().equalsIgnoreCase(id.trim())) {
                return u;
            }
        }
        return null;
    }

    /**
     * Retorna uma cópia defensiva da lista de usuários cadastrados.
     *
     * @return nova lista com os usuários
     */
    public List<Usuario> listarUsuarios() {
        return new ArrayList<>(usuarios);
    }

    /**
     * Realiza o empréstimo de um item para um usuário, aplicando regras de existência,
     * disponibilidade, capacidade de empréstimo e limite do perfil do usuário.
     *
     * @param codigoItem código do item no acervo
     * @param idUsuario  identificador do usuário
     * @return registro {@link Emprestimo} criado
     * @throws ItemNaoEncontradoException    se o item não existir
     * @throws UsuarioNaoEncontradoException se o usuário não existir
     * @throws ItemIndisponivelException     se o item não estiver disponível
     * @throws LimiteExcedidoException      se o usuário já atingiu o limite de itens
     * @throws UnsupportedOperationException se o item não puder ser emprestado (ex.: obra de referência)
     */
    public Emprestimo emprestar(String codigoItem, String idUsuario) {
        ItemAcervo item = buscarItem(codigoItem);
        if (item == null) {
            throw new ItemNaoEncontradoException(codigoItem);
        }

        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario == null) {
            throw new UsuarioNaoEncontradoException(idUsuario);
        }

        if (!item.estaDisponivel()) {
            throw new ItemIndisponivelException(item.getTitulo());
        }

        if (!usuario.podePegarMais()) {
            throw new LimiteExcedidoException(usuario.getNome(), usuario.getTipo().getLimiteItens());
        }

        item.emprestar();
        usuario.registrarRetirada(item);

        Emprestimo emprestimo = new Emprestimo(item, usuario);
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    /**
     * Registra a devolução de um item emprestado, libera o item, atualiza o usuário
     * e calcula eventual multa por atraso.
     *
     * @param codigoItem código do item a ser devolvido
     * @return valor da multa calculada em reais (0.0 se no prazo)
     * @throws ItemNaoEncontradoException se o item não existir
     * @throws IllegalStateException      se não houver empréstimo ativo para o item
     */
    public double devolver(String codigoItem) {
        ItemAcervo item = buscarItem(codigoItem);
        if (item == null) {
            throw new ItemNaoEncontradoException(codigoItem);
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
        return multa;
    }

    /**
     * Retorna todos os empréstimos (ativos e concluídos) vinculados a um usuário.
     *
     * @param idUsuario identificador do usuário
     * @return lista de empréstimos do usuário
     * @throws UsuarioNaoEncontradoException se o usuário não existir
     */
    public List<Emprestimo> historicoPorUsuario(String idUsuario) {
        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario == null) {
            throw new UsuarioNaoEncontradoException(idUsuario);
        }
        List<Emprestimo> historico = new ArrayList<>();
        for (Emprestimo emp : emprestimos) {
            if (emp.getUsuario().equals(usuario)) {
                historico.add(emp);
            }
        }
        return historico;
    }
}