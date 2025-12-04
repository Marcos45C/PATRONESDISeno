package ejemPatrones.ejer1;

public class PendienteDePago implements EstadoPedido{
    private Pedido pedido;

    @Override
    public void intentarpagar() {
        System.out.println("LISTO, YA ESTA PAGADO");
        pedido.setState(new Pagado());
    }

    @Override
    public void enviar() {
        System.out.println("no esta permitido");
    }

    @Override
    public void cancelar() {
        System.out.println("cancelado!");
    }

    @Override
    public void estadoPedido() {
        System.out.println("estoy sin pagar");
    }

    @Override
    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }
}
