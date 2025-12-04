package FactoryMethod.paricalProfe;

// Creador Concreto
public class AplicacionTexto extends Aplicacion {

    // 🌟 Implementación del Factory Method 🌟
    @Override
    protected Documento crearDocumento() {
        // Devuelve el producto concreto específico (DocumentoTexto)
        return new DocumentoTexto();
    }
}