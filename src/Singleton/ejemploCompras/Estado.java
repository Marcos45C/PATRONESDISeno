package Singleton.ejemploCompras;
public abstract class Estado {
    public void cancelar(Compra compra) throws OperacionNoPermitida
    {compra.setEstado(Cancelada.getInstance());}

    public void enviar(Compra compra) throws OperacionNoPermitida
    {throw new OperacionNoPermitida("No permitido");
    }
    public void agregarProducto(Producto p,Compra compra)throws OperacionNoPermitida
    {throw new OperacionNoPermitida("No permitido");
    }
    public void establecerFormaPago(FormaPago fp,Compra compra)throws OperacionNoPermitida
    {throw new OperacionNoPermitida("No permitido");
    }
    public void validarPago(Compra compra)throws OperacionNoPermitida
    {throw new OperacionNoPermitida("No permitido");
    }
    public void verificarStock(Compra compra)throws OperacionNoPermitida
    {throw new OperacionNoPermitida("No permitido");
    }
}
