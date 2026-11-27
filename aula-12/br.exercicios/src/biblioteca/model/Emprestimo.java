package biblioteca.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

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

    public ItemAcervo getItem() {
        return item;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public LocalDate getDataPrevista() {
        return dataPrevista;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public boolean estaAtivo() {
        return dataDevolucao == null;
    }

    public double registrarDevolucao() {
        this.dataDevolucao = LocalDate.now();
        return calcularMulta();
    }

    public double calcularMulta() {
        LocalDate referencia = (dataDevolucao != null) ? dataDevolucao : LocalDate.now();
        if (!referencia.isAfter(dataPrevista)) {
            return 0.0;
        }
        long diasAtraso = ChronoUnit.DAYS.between(dataPrevista, referencia);
        return diasAtraso * 1.0; // R$ 1,00 por dia de atraso
    }

    @Override
    public String toString() {
        String status = estaAtivo()
                ? "Ativo (previsto para " + dataPrevista + ")"
                : "Devolvido em " + dataDevolucao;
        return String.format("Item: %s | Usuário: %s | %s",
                item.getCodigo(), usuario.getNome(), status);
    }
}