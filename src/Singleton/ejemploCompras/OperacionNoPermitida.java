package Singleton.ejemploCompras;
public class OperacionNoPermitida extends Exception {

    public OperacionNoPermitida() {
    }

    public OperacionNoPermitida(String msg) {
        super(msg);
    }
}
