package FactoryMethod.paricalProfe;

// Cliente
public class DemoFactoryMethod {
    public static void main(String[] args) {
        System.out.println("--- Aplicación de Procesamiento de Texto ---");
        Aplicacion editorTexto = new AplicacionTexto();
        editorTexto.nuevoDocumento();
        editorTexto.nuevoDocumento();

        System.out.println("\n--- Aplicación de Hoja de Cálculo ---");
        Aplicacion hojaCalculoApp = new AplicacionHojaCalculo();
        hojaCalculoApp.nuevoDocumento();

        // El cliente (main) interactúa con la interfaz Aplicacion y Documento,
        // sin saber *qué* documentos concretos se están creando.
        System.out.println("\nDocumentos creados por el Editor de Texto:");
        for (Documento doc : editorTexto.getDocumentos()) {
            doc.guardar();
        }
    }
}