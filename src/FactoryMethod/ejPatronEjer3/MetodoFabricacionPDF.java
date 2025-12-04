package FactoryMethod.ejPatronEjer3;
import java.util.ArrayList;
import java.util.List;

public abstract class MetodoFabricacionPDF {
    // Lista para guardar los documentos creados
    private List<GenerarPDF> generarPDF = new ArrayList<>();

    protected abstract GenerarPDF factoryMethod();

    // Método que utiliza el Factory Method
    public void nuevoDocumento() {
        GenerarPDF generarPDFs = factoryMethod(); // Llama al Factory Method
        generarPDF.add(generarPDFs);
        System.out.println("Se ha creado un nuevo documento: " + generarPDFs.getClass().getSimpleName());
        generarPDFs.operation();
    }
    // Método de demostración
    public List<GenerarPDF> getDocumentos() {
        return generarPDF;
    }
}
