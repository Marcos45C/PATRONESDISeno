package FactoryMethod.parcial2Ejer1;

public class DocumentoTexto extends Documento {
    @Override
    public void abrir() {
        System.out.println("Abriendo documento de texto.");
    }

    @Override
    public void mostrarTipo() {
        System.out.println("Documento Creado: Texto (TXT)");
    }
}
