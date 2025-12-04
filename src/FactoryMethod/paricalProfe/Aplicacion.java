package FactoryMethod.paricalProfe;

import java.util.ArrayList;
import java.util.List;

// Creador (Abstracto)
public abstract class Aplicacion {

    // Lista para guardar los documentos creados
    private List<Documento> documentos = new ArrayList<>();

    // El Factory Method
    // Este método es abstracto y debe ser implementado por las subclases.
    protected abstract Documento crearDocumento();

    // Método que utiliza el Factory Method
    public void nuevoDocumento() {
        Documento documento = crearDocumento(); // Llama al Factory Method
        documentos.add(documento);
        System.out.println("Se ha creado un nuevo documento: " + documento.getClass().getSimpleName());
        documento.abrir();
    }

    // Método de demostración
    public List<Documento> getDocumentos() {
        return documentos;
    }
}