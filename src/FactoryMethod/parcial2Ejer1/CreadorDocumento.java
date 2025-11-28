package FactoryMethod.parcial2Ejer1;


//El Creador declara el metodo de fabricación abstracto (crearDocumento()), que es lo que permite a las subclases decidir
//qué objeto instanciar. También contiene la lógica central del negocio (nuevaOperacion()) que opera sobre el producto
//genérico.

public abstract class CreadorDocumento {

    /**
     * El Factory Method. Declara el método de fabricación que debe ser
     * implementado por las subclases para producir un Producto Concreto.
     * Es abstracto para delegar la instanciación a las subclases [3].
     */
    protected abstract Documento crearDocumento();

    /**
     * Lógica de Negocio (El cliente de la fábrica).
     * Este método es independiente del tipo de Documento que se crea (DocumentoTexto, DocumentoHojaCalculo, etc.),
     * ya que solo trabaja con la interfaz Documento [2].
     */
    public Documento crearYProcesarNuevoDocumento() {
        // Llama al método de fábrica. Se crea el documento,
        // pero la clase CreadorDocumento no sabe cuál [4].
        Documento documento = crearDocumento();

        System.out.println("\n--- Ejecutando lógica genérica de creación ---");
        documento.mostrarTipo();
        documento.abrir();
        System.out.println("--------------------------------------------");

        return documento;
    }
}