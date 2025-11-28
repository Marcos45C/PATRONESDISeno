package FactoryMethod.parcial2Ejer1;

public class CreadorDocumentoPresentacion extends CreadorDocumento {
    @Override
    protected Documento crearDocumento() {
        // Devuelve el DocumentoPresentacion específico
        return new DocumentoPresentacion();
    }
}