package Decorator.Ejem3;

public class DocumentoBase implements Documento {
    private String contenido;

    public DocumentoBase(String contenido) {
        this.contenido = contenido;
    }

    @Override
    public void imprimir() {
        System.out.println("--- IMPRESIÓN DEL CONTENIDO ORIGINAL ---");
        System.out.println(this.contenido);
        System.out.println("--------------------------------------");
    }
}