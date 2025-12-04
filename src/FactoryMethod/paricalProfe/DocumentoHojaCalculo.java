package FactoryMethod.paricalProfe;

// Producto Concreto
public class DocumentoHojaCalculo implements Documento {
    @Override
    public void abrir() {
        System.out.println("Abriendo una Hoja de Cálculo.");
    }

    @Override
    public void guardar() {
        System.out.println("Guardando una Hoja de Cálculo.");
    }
}