package FactoryMethod.parcial2Ejer1;

public class CreadorHojaCalculo extends CreadorDocumento {
    @Override
    protected Documento crearDocumento() {
        // Devuelve el DocumentoHojaCalculo específico
        return new DocumentoHojaCalculo();
    }
}