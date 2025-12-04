package FactoryMethod.paricalProfe;

// Creador Concreto
public class AplicacionHojaCalculo extends Aplicacion {

    // 🌟 Implementación del Factory Method 🌟
    @Override
    protected Documento crearDocumento() {
        // Devuelve el producto concreto específico (DocumentoHojaCalculo)
        return new DocumentoHojaCalculo();
    }
}