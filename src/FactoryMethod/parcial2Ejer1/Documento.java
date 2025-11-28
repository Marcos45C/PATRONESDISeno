package FactoryMethod.parcial2Ejer1;

public abstract class Documento {

    // Metodo común que todos los documentos deben implementar
    public abstract void abrir();

    // Metodo auxiliar para demostrar la existencia del documento
    public abstract void mostrarTipo();
}

//aca se define  la interfaz común para los objetos que se van a crear