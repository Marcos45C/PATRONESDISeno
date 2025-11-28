package FactoryMethod.parcial2Ejer1;

public class DocumentoPresentacion extends Documento {
    @Override
    public void abrir() {
        System.out.println("Abriendo presentación de diapositivas.");
    }

    @Override
    public void mostrarTipo() {
        System.out.println("Documento Creado: Presentación (PPTX)");
    }
}