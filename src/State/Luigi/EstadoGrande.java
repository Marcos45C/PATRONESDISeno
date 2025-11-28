package State.Luigi;

public class EstadoGrande implements EstadoPersonaje {

    @Override
    public void saltar(Personaje p) {
        System.out.println("-> Personaje2 salta MÁS ALTO."); // Comportamiento 'grande' [1]
    }

    @Override
    public void disparar(Personaje p) {
        System.out.println("-> Personaje2 grande: No puede disparar."); // Comportamiento 'grande' [1]
    }

    @Override
    public void adquirirHongo(Personaje p) {
        System.out.println("-> Adquiere hongo: Transición a estado FUEGO.");
        // Transición: Grande -> Fuego [1]
        p.setEstado(new EstadoFuego());
    }

    @Override
    public void serAlcanzado(Personaje p) {
        System.out.println("-> Golpe recibido: Transición a estado PEQUEÑO.");
        // Transición: Grande -> Pequeño [1]
        p.setEstado(new EstadoPequeno());
    }

    @Override
    public String toString() {
        return "GRANDE";
    }
}