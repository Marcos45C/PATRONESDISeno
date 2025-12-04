package Proxy;

// --------------------
// D. EL PROXY: ProxyDocumentoServicio
// --------------------
/**
 * El sustituto o intermediario (Proxy) que controla el acceso al servicio real.
 * Implementa Proxy de Protección y Proxy Virtual.
 */
class ProxyDocumentoServicio implements IDocumentoServicio {

    // Referencia al objeto real, inicializada perezosamente (lazy initialization)
    private DocumentoServicioReal servicioReal;

    // Inicialización perezosa (Proxy Virtual)
    private DocumentoServicioReal getServicioReal() {
        if (servicioReal == null) {
            System.out.println("\n[PROXY] Inicializando servicio real (costoso) bajo demanda...");
            this.servicioReal = new DocumentoServicioReal();
        }
        return servicioReal;
    }

    @Override
    public void listarDocumentos(Usuario usuario) {
        // Se permite listar a todos los usuarios sin chequeos complejos.
        // Se delega al servicio real sin demora.
        getServicioReal().listarDocumentos(usuario);
    }

    @Override
    public void descargarDocumento(String nombreDocumento, Usuario usuario) {
        String rol = usuario.getRol();

        System.out.println("\n[PROXY] Solicitud de descarga de '" + nombreDocumento + "' por usuario " + usuario.getNombre() + " (Rol: " + rol + ")");

        // 1. Aplicar la lógica de seguridad (Proxy de Protección)
        if ("Administrador".equalsIgnoreCase(rol)) {
            System.out.println("[PROXY] Verificación de permisos: Rol Administrador. Acceso concedido.");

            // 2. Si el acceso es concedido, se delega al objeto real.
            // Esto evita sobrecargar el servicio con intentos fallidos (Proxy Virtual/Control de Recursos).
            getServicioReal().descargarDocumento(nombreDocumento, usuario);

        } else if ("Lector".equalsIgnoreCase(rol)) {

            // 3. Negar el acceso y registrar el intento.
            System.out.println("[PROXY] Verificación de permisos: Rol Lector. Acceso DENEGADO.");
            System.out.println("[PROXY] REGISTRO: Intento de descarga fallido registrado para el Lector: " + usuario.getNombre());

        } else {
            System.out.println("[PROXY] Error: Rol de usuario desconocido. Acceso DENEGADO.");
        }
    }
}