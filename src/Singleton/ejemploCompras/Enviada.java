package Singleton.ejemploCompras;
public class Enviada extends Estado {
    private static final Enviada INSTANCE = new Enviada();
    private Enviada() {}
    public static Enviada getInstance()
        {return INSTANCE;}

    public void cancelar(Compra compra) throws OperacionNoPermitida
    {throw new OperacionNoPermitida("No permitido");
    }
}
