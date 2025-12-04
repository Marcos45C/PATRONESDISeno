package ejemPatrones.ejer1;

public class Pagado  implements EstadoPedido {
    private Pedido pedido;

    @Override
    public void intentarpagar() {
        System.out.println("YA ESTA PAGADO");
    }

    @Override
    public void enviar() {
        System.out.println("enviandoo");
        pedido.setState(new Enviado());
    }

    @Override
    public void cancelar() {
        System.out.println("cancelado!");
    }

    @Override
    public void estadoPedido() {
        System.out.println("estoy pagado");
    }

    @Override
    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }
}
