package Proxy;

// --------------------
// E. CLIENTE DE PRUEBA
// --------------------
public class DemoAccesoDocumentos {
    public static void main(String[] args) {
        // El cliente usa el Proxy en lugar del servicio real
        IDocumentoServicio proxy = new ProxyDocumentoServicio();

        // Usuarios
        Usuario admin = new Usuario("Maria", "Administrador");
        Usuario lector = new Usuario("Pedro", "Lector");

        System.out.println("==================================================");
        System.out.println("PRUEBA 1: Usuario Lector intenta listar y descargar.");
        System.out.println("==================================================");

        // 1. El Lector lista documentos (Permitido)
        proxy.listarDocumentos(lector);

        // 2. El Lector intenta descargar (Denegado y Registrado)
        proxy.descargarDocumento("Informe_Confidencial_B.docx", lector);

        System.out.println("\n\n==================================================");
        System.out.println("PRUEBA 2: Usuario Administrador intenta descargar.");
        System.out.println("==================================================");

        // 3. El Administrador descarga (Permitido)
        // La costosa operación del servicio real se ejecuta.
        proxy.descargarDocumento("Documento_Secreto_A.pdf", admin);
    }
}