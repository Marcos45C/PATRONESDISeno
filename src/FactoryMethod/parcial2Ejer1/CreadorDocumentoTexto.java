package FactoryMethod.parcial2Ejer1;

public class CreadorDocumentoTexto extends CreadorDocumento {
    @Override
    protected Documento crearDocumento() {
        // Devuelve el DocumentoTexto específico
        return new DocumentoTexto();
    }
}