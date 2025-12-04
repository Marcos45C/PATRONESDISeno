package Singleton.ejemploCompras;
public class Aceptada extends Estado {
    private static Aceptada instance;

    private Aceptada()
   {}

    public synchronized static Aceptada getInstance()
    {
      if (instance == null) instance = new Aceptada();
      return instance;
    }

    @Override
    public void enviar(Compra compra) {
        compra.setEstado(Enviada.getInstance());
    }
}
