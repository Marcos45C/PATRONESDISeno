package Singleton.ejemploCompras;
import java.util.ArrayList;
import java.util.List;

public class Compra {
    private Estado estado;
    private List<Producto> productos;
    private FormaPago formaPago;

    public Compra()
    {productos = new ArrayList<Producto>();}

    public void setFormaPago(FormaPago formaPago) {
        this.formaPago = formaPago;
    }

    public void addProducto(Producto p){productos.add(p);}
    public void setEstado(Estado estado){this.estado = estado;}

    ///  /////////////////

    public void agregarProducto(Producto p) throws OperacionNoPermitida
    {
        estado.agregarProducto(new Producto(),this);
    }
    public void establecerFormaPago(FormaPago fp)throws OperacionNoPermitida{
        estado.establecerFormaPago(fp,this);
    }
    public void validarPago()throws OperacionNoPermitida{
        estado.validarPago(this);}
    public void verificarStock()throws OperacionNoPermitida{
        estado.verificarStock(this);}
    public void enviar()throws OperacionNoPermitida{
        estado.enviar(this);}
    public void cancelar()throws OperacionNoPermitida{
        estado.cancelar(this);}
}
