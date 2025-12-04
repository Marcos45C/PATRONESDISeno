package Singleton.ejemploCompras;

public class Pagada extends Estado {
    @Override
    public void verificarStock(Compra compra) {
       if (true) //si hay stock
           compra.setEstado(Aceptada.getInstance());
    }
}
