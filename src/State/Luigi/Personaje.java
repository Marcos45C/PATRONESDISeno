package State.Luigi;

public class Personaje {

    // Relación de agregación/composición: el Personaje2 tiene un Estado.
    private EstadoPersonaje estado;

    // Constructor: El personaje inicia en estado 'pequeño' [1]
    public Personaje() {
        System.out.println("--- Personaje2 creado en estado inicial ---");
        this.estado = new EstadoPequeno();
        System.out.println("ESTADO ACTUAL: " + estado);
    }

    // Método para cambiar el estado (usado por los objetos de estado concretos)
    public void setEstado(EstadoPersonaje nuevoEstado) {
        this.estado = nuevoEstado;
        System.out.println("ESTADO ACTUAL: " + nuevoEstado);
    }

    // --- Métodos de Acción que delegan en el estado ---

    public void saltar() {
        System.out.print("[SALTAR] ");
        this.estado.saltar(this); // Delega al objeto de estado actual
    }

    public void disparar() {
        System.out.print("[DISPARAR] ");
        this.estado.disparar(this); // Delega al objeto de estado actual
    }

    public void adquirirHongo() {
        System.out.print("[HONGO] ");
        this.estado.adquirirHongo(this); // Delega al objeto de estado actual (posible transición)
    }

    public void serAlcanzado() {
        System.out.print("[DANO] ");
        this.estado.serAlcanzado(this); // Delega al objeto de estado actual (posible transición)
    }

    public EstadoPersonaje getEstado() {
        return estado;
    }
    // --- DEMOSTRACIÓN DE USO (Cliente) ---
    public static void main(String[] args) {
        Personaje mario = new Personaje();

        System.out.println("\n--- Ciclo 1: Estando PEQUEÑO ---");
        mario.saltar();
        mario.disparar();
        mario.serAlcanzado(); // Muere si es pequeño

        System.out.println("\n--- Ciclo 2: Power Up y Estado GRANDE ---");
        mario = new Personaje(); // Reiniciar personaje para la prueba
        mario.adquirirHongo(); // Pasa a Grande
        mario.saltar();
        mario.disparar();
        mario.serAlcanzado(); // Pasa a Pequeño

        System.out.println("\n--- Ciclo 3: Power Up total y Estado FUEGO ---");
        mario.adquirirHongo(); // Pequeño -> Grande
        mario.adquirirHongo(); // Grande -> Fuego
        mario.saltar();
        mario.disparar();
        mario.adquirirHongo(); // Se mantiene en Fuego

        System.out.println("\n--- Ciclo 4: Recibir daño en FUEGO ---");
        mario.serAlcanzado(); // Fuego -> Grande
        mario.saltar();

        System.out.println("\n--- Ciclo 5: Recibir daño en GRANDE ---");
        mario.serAlcanzado(); // Grande -> Pequeño
        mario.disparar();
    }
}