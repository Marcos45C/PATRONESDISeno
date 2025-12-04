package FactoryMethod.paricalProfe;

// Producto Concreto
public class DocumentoTexto implements Documento {
    @Override
    public void abrir() {
        System.out.println("Abriendo un documento de Texto.");
    }

    @Override
    public void guardar() {
        System.out.println("Guardando un documento de Texto.");
    }
}