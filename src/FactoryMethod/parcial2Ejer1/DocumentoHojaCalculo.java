package FactoryMethod.parcial2Ejer1;

public class DocumentoHojaCalculo extends Documento {
    @Override
    public void abrir() {
        System.out.println("Abriendo hoja de cálculo.");
    }

    @Override
    public void mostrarTipo() {
        System.out.println("Documento Creado: Hoja de Cálculo (XLSX)");
    }
}