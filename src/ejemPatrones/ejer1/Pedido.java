package ejemPatrones.ejer1;



public class Pedido {
    private EstadoPedido estado;

    public Pedido() {
        setState(new PendienteDePago());
    }

    public void setState(EstadoPedido estado) {
        this.estado = estado;
        this.estado.setPedido(this);
    }

    public void intentarpagar() {
        this.estado.intentarpagar();
    }

    public void enviar() {
        this.estado.enviar();
    }

    public void cancelar() {
        this.estado.cancelar();
    }

    public void estadoPedido() {
        this.estado.estadoPedido();
    }
}
