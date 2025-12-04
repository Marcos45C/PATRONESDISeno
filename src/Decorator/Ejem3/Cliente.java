package Decorator.Ejem3;

public class Cliente {
    public static void main(String[] args) {
        // Contenido base del documento
        Documento documentoSimple = new DocumentoBase("Este es el informe trimestral.");

        // Requerimiento 1: Solo Numeración
        System.out.println("--- PRUEBA 1: Documento con Numeración ---");
        Documento numerado = new NumeracionDecorator(documentoSimple);
        numerado.imprimir();

        System.out.println("\n--- PRUEBA 2: Documento con Marca de Agua y Numeración ---");
        // Requerimiento 2: Marca de Agua Y Numeración (anidamiento recursivo)

        // El documento base es envuelto primero por NumeracionDecorator
        Documento docNumerado = new NumeracionDecorator(documentoSimple);

        // Luego, el documento resultante (docNumerado) es envuelto por MarcaAguaDecorator
        Documento combinado = new MarcaAguaDecorator(docNumerado);

        combinado.imprimir();


        System.out.println("\n--- PRUEBA 3: Alta Resolución, Numeración y Marca de Agua ---");
        // Requerimiento 3: Triple Decoración

        // 1. Empieza con la base
        Documento d = new DocumentoBase("Contrato importante.");

        // 2. Le añade Alta Resolución
        d = new AltaResolucionDecorator(d);

        // 3. Le añade Numeración
        d = new NumeracionDecorator(d);

        // 4. Le añade Marca de Agua
        d = new MarcaAguaDecorator(d);

        d.imprimir();
    }
}