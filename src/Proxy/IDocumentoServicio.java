package Proxy;
/**
 * Define la interfaz común (Subject) para el Sujeto Real y el Proxy.
 */
interface IDocumentoServicio {
    void listarDocumentos(Usuario usuario);
    void descargarDocumento(String nombreDocumento, Usuario usuario);
}