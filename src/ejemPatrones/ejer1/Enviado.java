package ejemPatrones.ejer1;

public class Enviado  implements EstadoPedido{
    private Pedido pedido;

    @Override
    public void intentarpagar() {
        System.out.println("error");
    }

    @Override
    public void enviar() {
        System.out.println("error");

    }

    @Override
    public void cancelar() {
        System.out.println("error");
    }

    @Override
    public void estadoPedido() {
        System.out.println("estoy enviando");
        pedido.setState(new Entregado());
    }

    @Override
    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }
}
