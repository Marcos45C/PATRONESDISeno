package State.Luigi;

public class EstadoPequeno implements EstadoPersonaje {

    @Override
    public void saltar(Personaje p) {
        System.out.println("-> Personaje2 salta normalmente."); // Comportamiento 'pequeño' [1]
    }

    @Override
    public void disparar(Personaje p) {
        System.out.println("-> Personaje2 pequeño: No puede disparar."); // Comportamiento 'pequeño' [1]
    }

    @Override
    public void adquirirHongo(Personaje p) {
        System.out.println("-> Adquiere hongo: Transición a estado GRANDE.");
        // Transición: Pequeño -> Grande [1]
        p.setEstado(new EstadoGrande());
    }

    @Override
    public void serAlcanzado(Personaje p) {
        System.out.println("¡MUERTE! El personaje pequeño ha sido alcanzado."); // Pérdida total de poder [1]
        // Dependiendo del juego, aquí podría establecerse un estado 'Muerto' o finalizar el programa.
        // p.setEstado(new EstadoMuerto());
    }

    @Override
    public String toString() {
        return "PEQUEÑO";
    }
}