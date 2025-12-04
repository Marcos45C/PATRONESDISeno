package Decorator.Ejem3;

public class AltaResolucionDecorator extends DocumentoDecorator {

    public AltaResolucionDecorator(Documento componente) {
        super(componente);
    }

    @Override
    public void imprimir() {
        // 1. Añade la responsabilidad antes
        System.out.println(">>> Estableciendo IMPRESIÓN EN ALTA RESOLUCIÓN (600 DPI) <<<");

        // 2. Llama al componente envuelto
        super.imprimir();
    }
}