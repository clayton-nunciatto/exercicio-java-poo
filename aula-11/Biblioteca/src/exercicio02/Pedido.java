package exercicio02;

public class Pedido {
    private final String numero;
    private StatusPedido status;

    public Pedido(String numero) {
        this.numero = numero;
        this.status = StatusPedido.AGUARDANDO;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public void avancarStatus() {
        switch (status) {
            case AGUARDANDO -> status = StatusPedido.PAGO;
            case PAGO -> status = StatusPedido.ENVIADO;
            case ENVIADO -> status = StatusPedido.ENTREGUE;
            case ENTREGUE, CANCELADO -> throw new IllegalStateException(
                    "Não é possível avançar o status a partir de " + status);
        }
    }

    public void cancelar() {
        if (status == StatusPedido.ENTREGUE) {
            throw new IllegalStateException("Não é possível cancelar um pedido já entregue.");
        }
        if (status == StatusPedido.CANCELADO) {
            throw new IllegalStateException("O pedido já está cancelado.");
        }
        this.status = StatusPedido.CANCELADO;
    }

    public static void main(String[] args) {
        Pedido pedido = new Pedido("PED-001");
        System.out.println("Inicial: " + pedido.getStatus());

        pedido.avancarStatus(); // AGUARDANDO -> PAGO
        pedido.avancarStatus(); // PAGO -> ENVIADO
        pedido.avancarStatus(); // ENVIADO -> ENTREGUE
        System.out.println("Após avanços: " + pedido.getStatus());

        try {
            pedido.cancelar(); // deve lançar IllegalStateException
        } catch (IllegalStateException e) {
            System.out.println("Bloqueado: " + e.getMessage());
        }
    }
}