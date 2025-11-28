package PatronAdapter.Adapter;

// Adaptee: El objeto con la interfaz incompatible (no se puede modificar)
public class MotorElectrico {
    private boolean conectado = false;

    public MotorElectrico() {
        System.out.println("Creando motor electrico");
        this.conectado = false;
    } //

    // Métodos específicos del Motor Eléctrico (Adaptee)
    public void conectar() {
        System.out.println("Conectando motor electrico");
        this.conectado = true;
    }
    public void activar() {
        // Lógica de activación...
    }
    public void moverMasRapido() {
        // Lógica de aceleración...
    }
    public void detener() {
        // Lógica de detención...
    }
    public void desconectar() {
        System.out.println("Desconectando motor electrico...");
        this.conectado = false;
    } //
}
