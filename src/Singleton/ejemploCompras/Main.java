package Singleton.ejemploCompras;
public class Main {
    public static void main(String[] args) {
        Compra compra = new Compra();
        compra.setEstado(new Inicial());
   try {
    compra.agregarProducto(new Producto());
    compra.establecerFormaPago(new FormaPago());
    compra.agregarProducto(new Producto());
    compra.validarPago();
    //compra.agregarProducto(new Producto())
       compra.verificarStock();
    compra.enviar();
    //compra.cancelar();
    }catch (OperacionNoPermitida e) {e.printStackTrace();}
    }
}