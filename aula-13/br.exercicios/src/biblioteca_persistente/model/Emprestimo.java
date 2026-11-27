package biblioteca_persistente.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.function.Function;

public class Emprestimo {
    private final ItemAcervo item;
    private final Usuario usuario;
    private final LocalDate dataRetirada;
    private final LocalDate dataPrevista;
    private LocalDate dataDevolucao;

    public Emprestimo(ItemAcervo item, Usuario usuario) {
        this.item = item;
        this.usuario = usuario;
        this.dataRetirada = LocalDate.now();
        this.dataPrevista = dataRetirada.plusDays(usuario.getTipo().getDiasEmprestimo());
    }

    private Emprestimo(ItemAcervo item, Usuario usuario, LocalDate dataRetirada,
                       LocalDate dataPrevista, LocalDate dataDevolucao) {
        this.item = item;
        this.usuario = usuario;
        this.dataRetirada = dataRetirada;
        this.dataPrevista = dataPrevista;
        this.dataDevolucao = dataDevolucao;
    }

    public ItemAcervo getItem() { return item; }
    public Usuario getUsuario() { return usuario; }
    public LocalDate getDataPrevista() { return dataPrevista; }
    public boolean estaAtivo() { return dataDevolucao == null; }

    public double registrarDevolucao() {
        this.dataDevolucao = LocalDate.now();
        return calcularMulta();
    }

    public double calcularMulta() {
        LocalDate referencia = (dataDevolucao != null) ? dataDevolucao : LocalDate.now();
        if (!referencia.isAfter(dataPrevista)) {
            return 0.0;
        }
        long dias = ChronoUnit.DAYS.between(dataPrevista, referencia);
        return dias * 1.0;
    }

    public String toCsv() {
        String devolucaoStr = (dataDevolucao != null) ? dataDevolucao.toString() : "";
        return String.join(";",
                item.getCodigo(),
                usuario.getId(),
                dataRetirada.toString(),
                dataPrevista.toString(),
                devolucaoStr);
    }

    public static Emprestimo fromCsv(String linha,
                                     Function<String, ItemAcervo> buscadorItem,
                                     Function<String, Usuario> buscadorUsuario) {
        String[] c = linha.split(";", -1);
        if (c.length != 5) {
            throw new IllegalArgumentException("Linha de empréstimo inválida: " + linha);
        }
        ItemAcervo item = buscadorItem.apply(c[0].trim());
        Usuario usuario = buscadorUsuario.apply(c[1].trim());
        if (item == null || usuario == null) {
            throw new IllegalArgumentException("Referência quebrada no empréstimo: " + linha);
        }
        LocalDate retirada = LocalDate.parse(c[2].trim());
        LocalDate prevista = LocalDate.parse(c[3].trim());
        LocalDate devolucao = c[4].isBlank() ? null : LocalDate.parse(c[4].trim());

        Emprestimo emp = new Emprestimo(item, usuario, retirada, prevista, devolucao);
        if (emp.estaAtivo()) {
            item.emprestar();
            usuario.registrarRetirada(item);
        }
        return emp;
    }

    @Override
    public String toString() {
        String estado = estaAtivo() ? "ATIVO (prev. " + dataPrevista + ")" : "DEVOLVIDO em " + dataDevolucao;
        return String.format("Item %s | Usuário %s | %s", item.getCodigo(), usuario.getNome(), estado);
    }
}