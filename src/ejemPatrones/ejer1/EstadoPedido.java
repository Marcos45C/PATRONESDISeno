package ejemPatrones.ejer1;

public interface EstadoPedido {
    void intentarpagar();
    void enviar();
    void cancelar();
    void estadoPedido();

    void setPedido(Pedido pedido);
}
