package FactoryMethod.parcial2Ejer1;

public class DemoFactoryMethod {
    public static void main(String[] args) {

        // El cliente solo conoce la interfaz CreadorDocumento
        CreadorDocumento creador1 = new CreadorDocumentoTexto();
        CreadorDocumento creador2 = new CreadorHojaCalculo();
        CreadorDocumento creador3 = new CreadorDocumentoPresentacion();

        // Crear un documento de texto
        Documento doc1 = creador1.crearYProcesarNuevoDocumento();

        // Crear una hoja de cálculo
        Documento doc2 = creador2.crearYProcesarNuevoDocumento();

        // Crear una presentación
        Documento doc3 = creador3.crearYProcesarNuevoDocumento();

        // Incluso si el cliente tuviera una lista de creadores,
        // podría procesarlos todos polimórficamente:
        System.out.println("\n--- Procesando todos los documentos creados ---");

        // La clase Documento permite el Polimorfismo [5, 6]
        Documento[] documentos = {doc1, doc2, doc3};

        for (Documento d : documentos) {
            d.mostrarTipo();
        }
    }
}