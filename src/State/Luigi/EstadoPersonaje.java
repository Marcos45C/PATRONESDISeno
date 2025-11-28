package State.Luigi;

public interface EstadoPersonaje {

    // Todas las acciones posibles deben recibir el contexto (Personaje2 p)
    // para poder realizar transiciones de estado si es necesario.
    void saltar(Personaje p);
    void disparar(Personaje p);
    void adquirirHongo(Personaje p); // Power Up
    void serAlcanzado(Personaje p); // Recibir daño
}