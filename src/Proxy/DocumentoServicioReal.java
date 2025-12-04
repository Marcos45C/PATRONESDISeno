package Proxy;

/**
 * Clase del servicio real de descarga (RealSubject).
 * Esta simula la operación lenta y costosa.
 */
class DocumentoServicioReal implements IDocumentoServicio {

    @Override
    public void listarDocumentos(Usuario usuario) {
        System.out.println("[SERVICIO REAL] Acceso exitoso. Mostrando lista de documentos...");
        System.out.println("  - Documento_Secreto_A.pdf");
        System.out.println("  - Informe_Confidencial_B.docx");
        // Simulación de una operación rápida
    }

    @Override
    public void descargarDocumento(String nombreDocumento, Usuario usuario) {
        // Simula la operación lenta y pesada
        System.out.println("--- [SERVICIO REAL] Iniciando descarga pesada de '" + nombreDocumento + "'...");
        try {
            Thread.sleep(2000); // Simula el consumo de recursos/tiempo
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("--- [SERVICIO REAL] Descarga finalizada con éxito para " + usuario.getNombre());
    }
}