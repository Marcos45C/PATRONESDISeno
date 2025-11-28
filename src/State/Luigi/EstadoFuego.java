package State.Luigi;

public class EstadoFuego implements EstadoPersonaje {

    @Override
    public void saltar(Personaje p) {
        System.out.println("-> Personaje2 salta MÁS ALTO."); // Comportamiento 'fuego' [1]
    }

    @Override
    public void disparar(Personaje p) {
        System.out.println("-> ¡DISPARO DE FUEGO! Se lanza una bola de fuego."); // Comportamiento 'fuego' [1]
    }

    @Override
    public void adquirirHongo(Personaje p) {
        System.out.println("-> Adquiere hongo: Se mantiene en Fuego (posiblemente puntos extra)."); // No hay transición posterior [1]
    }

    @Override
    public void serAlcanzado(Personaje p) {
        System.out.println("-> Golpe recibido: Transición a estado GRANDE.");
        // Transición: Fuego -> Grande [1]
        p.setEstado(new EstadoGrande());
    }

    @Override
    public String toString() {
        return "FUEGO";
    }
}