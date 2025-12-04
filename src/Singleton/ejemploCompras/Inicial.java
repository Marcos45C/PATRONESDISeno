package Singleton.ejemploCompras;
public class Inicial extends Estado{

    public void agregarProducto(Producto p,Compra compra)
    {compra.addProducto(p);}

    public void establecerFormaPago(FormaPago fp,Compra compra)
    {
        compra.setFormaPago(fp);
    }

    public void validarPago(Compra compra){
        if (true) //validar que el pago sea correcto
            compra.setEstado(new Pagada());
    }
}
