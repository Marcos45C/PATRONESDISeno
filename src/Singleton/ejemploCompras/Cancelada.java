package Singleton.ejemploCompras;

public class Cancelada extends Estado {
    private final static Cancelada instance=new Cancelada();
    private Cancelada() {}
    public static Cancelada getInstance()
    {
        return instance;
    }

    public void cancelar(Compra compra) throws OperacionNoPermitida
    {throw new OperacionNoPermitida("No permitido");
    }
}
